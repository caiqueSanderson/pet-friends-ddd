package com.infnet.pet_friends.domain.shared;

public interface EventPublisher {
    void publish(DomainEvent event);
}
