package com.infnet.pet_friends.application.event.base;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class BaseEvent {
    private final UUID eventId;
    private final LocalDateTime occurredOn;

    protected BaseEvent(){
        this.eventId = UUID.randomUUID();
        this.occurredOn = LocalDateTime.now();
    }

    public UUID getEventId(){
        return eventId;
    }

    public LocalDateTime getOccurredOn(){
        return occurredOn;
    }

    public abstract String getEventName();
}
