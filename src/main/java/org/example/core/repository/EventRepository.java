package org.example.core.repository;

import org.example.core.stored.StoredEvent;
import org.example.models.enums.EventType;
import java.util.List;
import java.util.Optional;

public interface EventRepository {

    Optional<StoredEvent> getEventById(String eventId);

    StoredEvent writeEvent(StoredEvent event);

    List<StoredEvent> getAllEvents();

    List<StoredEvent> getEventsByEventType(EventType eventType);
}
