package com.infnet.pet_friends.infrastructure.repository;

import com.infnet.pet_friends.infrastructure.events.StoredEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoredEventRepository extends JpaRepository<StoredEvent, String> {
    List<StoredEvent> findByAggregateType(String aggregateType);
}
