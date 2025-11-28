package org.example.core.repository.impl;

import jakarta.inject.Inject;
import jakarta.persistence.TypedQuery;
import lombok.extern.slf4j.Slf4j; // ⬅️ ADDED
import org.example.core.repository.BookingRepository;
import org.example.core.stored.StoredBooking;
import org.example.models.enums.BookingStatus;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

@Slf4j
public class BookingRepositoryImpl implements BookingRepository {

    private final SessionFactory sessionFactory;

    @Inject
    public BookingRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Get all available bookings for a user
    public List<StoredBooking> getAllBookingsForUserId(String userId) {
        TypedQuery<StoredBooking> query = sessionFactory.getCurrentSession().createQuery(
                "FROM StoredBooking s WHERE s.userId = :userId",
                StoredBooking.class
        );
        query.setParameter("userId", userId);

        return query.getResultList();
    }

    // Gets a booking by its unique primary key ID.
    public Optional<StoredBooking> getBookingById(String bookingId) {
        // Used getCurrentSession() and simplified get()
        StoredBooking booking = sessionFactory.getCurrentSession().get(StoredBooking.class, bookingId);
        return Optional.ofNullable(booking);
    }

    public StoredBooking writeBooking(StoredBooking booking) {
        try {
            StoredBooking savedBooking = sessionFactory.getCurrentSession().merge(booking);
            log.info("Successfully wrote booking: {}", savedBooking.getBookingId());
            return savedBooking;
        } catch (Exception e) {
            log.error("Failed to write booking: {}", booking.getBookingId(), e);
            throw new RuntimeException("Failed to write booking: " + booking.getBookingId(), e);
        }
    }

    public boolean updateBookingStatus(String bookingId, BookingStatus status) {
        try {
            int updated = sessionFactory.getCurrentSession().createQuery(
                            "UPDATE StoredBooking s SET s.bookingStatus = :status " +
                                    "WHERE s.bookingId = :bookingId"
                    )
                    .setParameter("status", status)
                    .setParameter("bookingId", bookingId)
                    .executeUpdate();

            log.info("Updated status for booking {} to {}. Rows affected: {}", bookingId, status, updated);
            return updated > 0;
        } catch (Exception e) {
            log.error("Failed to update booking status for ID {}", bookingId, e);
            throw new RuntimeException("Failed to update booking status for ID: " + bookingId, e);
        }
    }
}