package org.example.core.repository.impl;

import jakarta.inject.Inject;
import jakarta.persistence.TypedQuery;
import lombok.extern.slf4j.Slf4j;
import org.example.core.repository.EventRepository;
import org.example.core.stored.StoredEvent;
import org.example.models.enums.EventType;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

@Slf4j
public class EventRepositoryImpl implements EventRepository {

    private final SessionFactory sessionFactory;

    @Inject
    public EventRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Optional<StoredEvent> getEventById(String eventId) {
        StoredEvent event = sessionFactory.getCurrentSession().get(StoredEvent.class, eventId);
        return Optional.ofNullable(event);
    }

    public StoredEvent writeEvent(StoredEvent event) {
        try {
            StoredEvent savedEvent = sessionFactory.getCurrentSession().merge(event);
            log.info("Successfully saved event: {}", savedEvent.getEventId());
            return savedEvent;
        } catch (Exception e) {
            log.error("Failed to write event: {}", event.getEventId(), e);
            throw new RuntimeException("Failed to write event: " + event.getEventId(), e);
        }
    }

    public List<StoredEvent> getAllEvents() {
        TypedQuery<StoredEvent> query = sessionFactory.getCurrentSession().createQuery(
                "FROM StoredEvent",
                StoredEvent.class
        );
        return query.getResultList();
    }

    public List<StoredEvent> getEventsByEventType(EventType eventType) {
        TypedQuery<StoredEvent> query = sessionFactory.getCurrentSession().createQuery(
                "FROM StoredEvent e WHERE e.eventType = :type",
                StoredEvent.class
        );
        query.setParameter("type", eventType);
        return query.getResultList();
    }
}