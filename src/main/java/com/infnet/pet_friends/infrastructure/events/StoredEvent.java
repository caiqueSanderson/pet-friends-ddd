package com.infnet.pet_friends.infrastructure.events;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stored_events")
public class StoredEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String aggregateType;
    private String eventType;

    @Column(columnDefinition = "TEXT")
    private String eventData;

    private LocalDateTime occurredOn;

    public StoredEvent() {}

    public StoredEvent(String aggregateType, String eventType, String eventData, LocalDateTime occurredOn) {
        this.aggregateType = aggregateType;
        this.eventType = eventType;
        this.eventData = eventData;
        this.occurredOn = occurredOn;
    }

    public String getId() { return id; }
    public String getAggregateType() { return aggregateType; }
    public String getEventType() { return eventType; }
    public String getEventData() { return eventData; }
    public LocalDateTime getOccurredOn() { return occurredOn; }
}
