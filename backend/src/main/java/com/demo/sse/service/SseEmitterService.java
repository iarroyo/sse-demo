package com.demo.sse.service;

import com.demo.sse.model.SseMessage;
import com.demo.sse.model.Topic;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@Slf4j
@RequiredArgsConstructor
public class SseEmitterService {

    private final ObjectMapper objectMapper;

    private record EmitterSession(
            String emitterId,
            String userId,
            SseEmitter emitter,
            Set<Topic> topics
    ) {}

    // userId -> active sessions (multiple devices/browsers per user)
    private final Map<String, CopyOnWriteArrayList<EmitterSession>> sessionsByUser = new ConcurrentHashMap<>();

    // emitterId -> session (for O(1) ownership & subscription lookup)
    private final Map<String, EmitterSession> sessionsById = new ConcurrentHashMap<>();

    public SseEmitter createEmitter(String userId) {
        String emitterId = UUID.randomUUID().toString();
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        EmitterSession session = new EmitterSession(
                emitterId,
                userId,
                emitter,
                ConcurrentHashMap.newKeySet()
        );

        // compute() runs atomically per key, so a concurrent cleanupSession can't drop the list
        // between "get or create" and "add" and orphan this session
        sessionsByUser.compute(userId, (k, list) -> {
            if (list == null) list = new CopyOnWriteArrayList<>();
            list.add(session);
            return list;
        });
        sessionsById.put(emitterId, session);

        Runnable cleanup = () -> cleanupSession(session);
        emitter.onCompletion(cleanup);
        emitter.onTimeout(cleanup);
        emitter.onError(e -> cleanup.run());

        // Send emitterId as the first event so the client can identify this connection
        try {
            emitter.send(SseEmitter.event()
                    .name("message")
                    .data(objectMapper.writeValueAsString(
                            Map.of("type", "emitter:id", "emitterId", emitterId))));
        } catch (IOException e) {
            log.warn("Failed to send emitter:id for emitterId={}", emitterId);
            cleanupSession(session);
            // Close the response instead of handing back an emitter that is no longer tracked
            emitter.completeWithError(e);
        }

        log.debug("SSE emitter created for user={}, emitterId={}", userId, emitterId);
        return emitter;
    }

    /**
     * Adds a topic subscription only if the emitterId exists and belongs to userId.
     *
     * @return true if the subscription was applied, false if emitterId is unknown or owned by another user
     */
    public boolean addSubscription(String userId, String emitterId, Topic topic) {
        EmitterSession session = getOwnedSession(userId, emitterId, "addSubscription");
        if (session == null) {
            return false;
        }
        session.topics().add(topic);
        log.debug("Subscription added: user={}, emitterId={}, topic={}", userId, emitterId, topic);
        return true;
    }

    /**
     * Removes a topic subscription only if the emitterId exists and belongs to userId.
     *
     * @return true if the unsubscription was applied, false if emitterId is unknown or owned by another user
     */
    public boolean removeSubscription(String userId, String emitterId, Topic topic) {
        EmitterSession session = getOwnedSession(userId, emitterId, "removeSubscription");
        if (session == null) {
            return false;
        }
        session.topics().remove(topic);
        log.debug("Subscription removed: user={}, emitterId={}, topic={}", userId, emitterId, topic);
        return true;
    }

    private EmitterSession getOwnedSession(String userId, String emitterId, String operation) {
        if (userId == null || emitterId == null) {
            log.warn("{}: null userId or emitterId", operation);
            return null;
        }
        EmitterSession session = sessionsById.get(emitterId);
        if (session == null) {
            log.warn("{}: unknown emitterId={} for user={}", operation, emitterId, userId);
            return null;
        }
        if (!session.userId().equals(userId)) {
            log.warn("{}: emitterId={} does not belong to user={}", operation, emitterId, userId);
            return null;
        }
        return session;
    }

    public void publish(String userId, Topic topic, Object payload) {
        List<EmitterSession> userSessions = sessionsByUser.get(userId);
        if (userSessions == null || userSessions.isEmpty()) return;

        SseMessage message = new SseMessage(topic, payload);
        String serialized;
        try {
            serialized = objectMapper.writeValueAsString(message);
        } catch (IOException e) {
            log.error("Failed to serialize SSE message for topic={}", topic, e);
            return;
        }

        List<EmitterSession> dead = new ArrayList<>();
        for (EmitterSession session : userSessions) {
            if (!session.topics().contains(topic)) {
                log.debug("Skipping publish: emitterId={} not subscribed to topic={}", session.emitterId(), topic);
                continue;
            }

            try {
                session.emitter().send(SseEmitter.event()
                        .name("message")
                        .data(serialized));
            } catch (IOException e) {
                log.debug("Dead emitter for user={}, emitterId={}, removing", userId, session.emitterId());
                dead.add(session);
            }
        }
        dead.forEach(this::cleanupSession);
    }

    public void publishToUsers(Iterable<String> userIds, Topic topic, Object payload) {
        for (String userId : userIds) {
            publish(userId, topic, payload);
        }
    }

    private void cleanupSession(EmitterSession session) {
        // Remove from sessionsById first so duplicate callbacks (onError + onCompletion) are idempotent
        if (sessionsById.remove(session.emitterId(), session)) {
            // computeIfPresent is atomic with createEmitter's compute(): the empty-check and the
            // removal can't interleave with a reconnect adding a new session to the same list
            sessionsByUser.computeIfPresent(session.userId(), (k, list) -> {
                list.remove(session);
                if (list.isEmpty()) {
                    log.debug("All emitters removed for user={}", session.userId());
                    return null;
                }
                return list;
            });
            log.debug("Emitter cleaned up: user={}, emitterId={}", session.userId(), session.emitterId());
        }
    }

    @Scheduled(fixedDelay = 25_000)
    public void sendHeartbeat() {
        sessionsByUser.forEach((userId, list) -> {
            List<EmitterSession> dead = new ArrayList<>();
            for (EmitterSession session : list) {
                try {
                    session.emitter().send(SseEmitter.event().comment("heartbeat"));
                } catch (IOException e) {
                    dead.add(session);
                }
            }
            dead.forEach(this::cleanupSession);
        });
    }

    public int getConnectedUserCount() {
        return sessionsByUser.size();
    }
}

