package com.infnet.pet_friends.infrastructure.events;

import com.infnet.pet_friends.domain.shared.DomainEvent;
import com.infnet.pet_friends.domain.shared.EventPublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class SimpleEventPublisher implements EventPublisher {

    private final ApplicationEventPublisher springPublisher;

    public SimpleEventPublisher(ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        springPublisher.publishEvent(event);
    }
}
