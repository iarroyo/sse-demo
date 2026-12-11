package com.demo.sse.delegate;

import com.demo.sse.gen.api.SseApiDelegate;
import com.demo.sse.gen.model.TopicDto;
import com.demo.sse.security.AuthenticatedUser;
import com.demo.sse.security.CurrentUser;
import com.demo.sse.service.SseEmitterService;
import com.demo.sse.web.ApiMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Optional;

import static com.demo.sse.web.BadRequestException.requireText;

@Service
@Slf4j
@RequiredArgsConstructor
public class SseApiDelegateImpl implements SseApiDelegate {

    private final SseEmitterService sseEmitterService;

    @Override
    public ResponseEntity<SseEmitter> connect() {
        // No JSON error body here: the client only accepts text/event-stream
        Optional<AuthenticatedUser> user = CurrentUser.find();
        if (user.isEmpty()) {
            return ResponseEntity.status(401).build();
        }

        log.info("SSE connection established for user={} ({})", user.get().getDisplayName(), user.get().getId());
        return ResponseEntity.ok()
                // Prevent proxy buffering of SSE
                .header("X-Accel-Buffering", "no")
                .header("Cache-Control", "no-cache")
                .header("Connection", "keep-alive")
                .body(sseEmitterService.createEmitter(user.get().getId()));
    }

    @Override
    public ResponseEntity<Void> subscribe(String emitterId, TopicDto topic) {
        requireText(topic.getEventName(), "eventName");
        String userId = CurrentUser.require().getId();
        // 404 for both unknown and foreign emitter IDs, so callers can't probe which IDs exist
        if (!sseEmitterService.addSubscription(userId, emitterId, ApiMapper.toTopic(topic))) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> unsubscribe(String emitterId, TopicDto topic) {
        requireText(topic.getEventName(), "eventName");
        String userId = CurrentUser.require().getId();
        if (!sseEmitterService.removeSubscription(userId, emitterId, ApiMapper.toTopic(topic))) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
