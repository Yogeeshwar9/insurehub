package com.insurehub.common.event;

import org.junit.jupiter.api.Test;

import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class EventEnvelopeTest {

    @Test
    void createBuildsVersionOneEnvelopeWithGeneratedIdAndTimestamp() {
        EventEnvelope<Map<String, String>> envelope = EventEnvelope.create(
                "CLAIM_APPROVED", "CLAIM", "claim-123", "trace-123", Map.of("status", "APPROVED"));

        assertNotNull(envelope.eventId());
        assertEquals("CLAIM_APPROVED", envelope.eventType());
        assertEquals(1, envelope.eventVersion());
        assertNotNull(envelope.occurredAt());
        assertEquals("CLAIM", envelope.aggregateType());
        assertEquals("claim-123", envelope.aggregateId());
        assertEquals("trace-123", envelope.traceId());
        assertEquals("APPROVED", envelope.payload().get("status"));
    }

    @Test
    void rejectsUnsupportedEventVersion() {
        assertThrows(IllegalArgumentException.class, () -> new EventEnvelope<>(
                java.util.UUID.randomUUID(), "CLAIM_APPROVED", 0, java.time.Instant.now(),
                "CLAIM", "claim-123", null, Map.of()));
    }
}
