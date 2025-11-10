package com.infnet.pet_friends.infrastructure.events;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
}
