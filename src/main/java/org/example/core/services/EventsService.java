package org.example.core.services;

import org.example.core.stored.StoredEvent;
import org.example.core.stored.StoredSeat;
import org.example.models.requests.EventCreateRequest;

import java.util.List;

public interface EventsService {
    String createEvent(final EventCreateRequest eventCreateRequest);
    StoredEvent getEvent(final String eventId);
    List<StoredSeat> getSeats(final String eventId);
}
