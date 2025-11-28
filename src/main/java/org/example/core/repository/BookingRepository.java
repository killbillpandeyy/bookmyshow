package org.example.core.repository;

import org.example.core.stored.StoredBooking;
import org.example.models.enums.BookingStatus;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {

    List<StoredBooking> getAllBookingsForUserId(String userId);

    Optional<StoredBooking> getBookingById(String bookingId);

    StoredBooking writeBooking(StoredBooking booking);

    boolean updateBookingStatus(String bookingId, BookingStatus status);
}
