package com.infnet.pet_friends.domain.shared;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class DomainEvent {
    private final UUID eventId;
    private final LocalDateTime occurredOn;

    protected DomainEvent() {
        this.eventId = UUID.randomUUID();
        this.occurredOn = LocalDateTime.now();
    }

    public UUID getEventId() { return eventId; }
    public LocalDateTime occurredOn() { return occurredOn; }
}
