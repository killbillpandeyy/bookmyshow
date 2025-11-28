package org.example.core.services.impl;

import com.google.inject.Inject;
import lombok.AllArgsConstructor;
import org.example.core.repository.EventRepository;
import org.example.core.repository.SeatRepository;
import org.example.core.services.EventsService;
import org.example.core.stored.StoredEvent;
import org.example.core.stored.StoredSeat;
import org.example.models.enums.SeatStatus;
import org.example.models.requests.EventCreateRequest;
import org.example.models.seats.Seat;
import org.example.models.utils.IdGenerator;

import java.util.List;

@AllArgsConstructor(onConstructor_ = @Inject)
public class EventsServiceImpl implements EventsService {

    private EventRepository eventRepository;
    private SeatRepository seatRepository;

    public String createEvent(final EventCreateRequest eventCreateRequest){
        final var eventId = IdGenerator.generateEventId();
        final var event = StoredEvent.builder().eventType(eventCreateRequest.getEventType())
                        .venue(eventCreateRequest.getVenue())
                        .eventId(eventId)
                        .build();
        this.eventRepository.writeEvent(event);
        eventCreateRequest.getSeatsList()
                .stream()
                .map(seat -> mapToStoredSeat(seat, eventId))
                .forEach(this.seatRepository::writeSeat);
        return eventId;
    }

    public StoredEvent getEvent(final String eventId){
        return this.eventRepository.getEventById(eventId).get();
    }

    public List<StoredSeat> getSeats(final String eventId){
        return this.seatRepository.getAllSeatsForEvent(eventId);
    }

    private StoredSeat mapToStoredSeat(Seat seat, String eventId) {
        return StoredSeat.builder()
                .eventId(eventId)
                .seatNumber(seat.getSeatNumber())
                .price(seat.getPrice())
                .seatType(seat.getSeatType())
                .seatStatus(SeatStatus.AVAILABLE)
                .build();
    }

}
