package com.scpes.common.event;

import org.slf4j.MDC;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record DomainEvent(
        UUID eventId,
        String topic,
        String type,
        Instant occurredAt,
        String correlationId,
        Map<String, Object> payload
) {
    public static DomainEvent of(String topic, String type, Map<String, Object> payload) {
        return new DomainEvent(
                UUID.randomUUID(),
                topic,
                type,
                Instant.now(),
                MDC.get("correlationId"),
                payload != null ? payload : Map.of()
        );
    }
}
