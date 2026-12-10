package com.demo.sse.controller;

import com.demo.sse.model.Topic;
import com.demo.sse.security.AuthenticatedUser;
import com.demo.sse.service.SseEmitterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/sse")
@RequiredArgsConstructor
public class SseSubscriptionController {

    private final SseEmitterService sseEmitterService;

    @PostMapping("/subscriptions")
    public ResponseEntity<?> subscribe(
            @RequestHeader("X-Emitter-Id") String emitterId,
            @RequestBody Topic topic,
            @AuthenticationPrincipal AuthenticatedUser user) {
        if (user == null) {
            return ResponseEntity.status(401).build();
        }
        if (topic.eventName() == null || topic.eventName().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "eventName is required"));
        }
        // 404 for both unknown and foreign emitter IDs, so callers can't probe which IDs exist
        if (!sseEmitterService.addSubscription(user.getId(), emitterId, topic)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/subscriptions")
    public ResponseEntity<?> unsubscribe(
            @RequestHeader("X-Emitter-Id") String emitterId,
            @RequestBody Topic topic,
            @AuthenticationPrincipal AuthenticatedUser user) {
        if (user == null) {
            return ResponseEntity.status(401).build();
        }
        if (topic.eventName() == null || topic.eventName().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "eventName is required"));
        }
        if (!sseEmitterService.removeSubscription(user.getId(), emitterId, topic)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
