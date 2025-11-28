package org.example.core.repository.impl;

import org.example.core.repository.SeatRepository;
import org.example.core.stored.StoredSeat;
import jakarta.inject.Inject;
import jakarta.persistence.TypedQuery;
import lombok.extern.slf4j.Slf4j;
import org.example.models.enums.SeatStatus;
import org.hibernate.SessionFactory;
import java.util.List;
import java.util.Optional;

@Slf4j
public class SeatRepositoryImpl implements SeatRepository {

    private final SessionFactory sessionFactory;

    @Inject
    public SeatRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Get all available seats for a given event ID
    public List<StoredSeat> getAllAvailableSeats(String eventId) {
        TypedQuery<StoredSeat> query = sessionFactory.getCurrentSession().createQuery(
                "FROM StoredSeat s WHERE s.eventId = :eventId AND s.seatStatus = :status",
                StoredSeat.class
        );
        query.setParameter("eventId", eventId);
        query.setParameter("status", SeatStatus.AVAILABLE);

        return query.getResultList();
    }

    // Get a seat by event ID and seat number
    public Optional<StoredSeat> getSeat(String eventId, String seatNumber) {
        TypedQuery<StoredSeat> query = sessionFactory.getCurrentSession().createQuery(
                "FROM StoredSeat s WHERE s.eventId = :eventId AND s.seatNumber = :seatNumber",
                StoredSeat.class
        );
        query.setParameter("eventId", eventId);
        query.setParameter("seatNumber", seatNumber);

        return query.getResultStream().findFirst();
    }

    // Get a seat by ID
    public Optional<StoredSeat> getSeatById(Long id) {
        // Simplified read operation using getCurrentSession().get()
        StoredSeat seat = sessionFactory.getCurrentSession().get(StoredSeat.class, id);
        return Optional.ofNullable(seat);
    }

    // Write a seat to table
    public StoredSeat writeSeat(StoredSeat seat) {
        try {
            // Simplified write operation using getCurrentSession().merge()
            StoredSeat savedSeat = sessionFactory.getCurrentSession().merge(seat);
            log.info("Successfully wrote seat: {}", savedSeat.getId());
            return savedSeat;
        } catch (Exception e) {
            log.error("Failed to write seat with ID: {}", seat.getId(), e);
            throw new RuntimeException("Failed to write seat", e);
        }
    }

    public boolean updateSeatStatus(String eventId, String seatNumber, SeatStatus status) {
        try {
            // Simplified update operation using getCurrentSession()
            int updated = sessionFactory.getCurrentSession().createQuery(
                            "UPDATE StoredSeat s SET s.seatStatus = :status " +
                                    "WHERE s.eventId = :eventId AND s.seatNumber = :seatNumber"
                    )
                    .setParameter("status", status)
                    .setParameter("eventId", eventId)
                    .setParameter("seatNumber", seatNumber)
                    .executeUpdate();

            log.info("Updated status for seat {} at event {} to {}. Rows affected: {}", seatNumber, eventId, status, updated);
            return updated > 0;
        } catch (Exception e) {
            log.error("Failed to update seat status for event {} and seat {}", eventId, seatNumber, e);
            throw new RuntimeException("Failed to update seat status", e);
        }
    }

    public List<StoredSeat> getAllSeatsForEvent(String eventId) {
        TypedQuery<StoredSeat> query = sessionFactory.getCurrentSession().createQuery(
                "FROM StoredSeat s WHERE s.eventId = :eventId",
                StoredSeat.class
        );
        query.setParameter("eventId", eventId);

        return query.getResultList();
    }
}