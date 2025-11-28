package org.example.core.services.impl;

import jakarta.inject.Inject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.core.dedupe.DedupeChecker;
import org.example.core.locking.LockingService;
import org.example.core.repository.BookingRepository;
import org.example.core.repository.EventRepository;
import org.example.core.repository.SeatRepository;
import org.example.core.services.BookingService;
import org.example.core.stored.StoredBooking;
import org.example.core.stored.StoredSeat;
import org.example.models.enums.BookingStatus;
import org.example.models.enums.SeatStatus;
import org.example.models.requests.EventBookingRequest;
import org.example.models.requests.PaymentDetails;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor(onConstructor_ = @Inject)
@Slf4j
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;
    private final EventRepository eventRepository;
    private final LockingService lockingService;
    private final DedupeChecker dedupeChecker;

    public StoredBooking createBooking(final String userId, final EventBookingRequest request){
        final String eventId = request.getEventId();
        if(dedupeChecker.isDuplicateAndRecord(request.getSessionId())){
            return null;
        }
        final List<String> seatNumbers = request.getSeatsList();
        final List<String> successfullyLockedSeats = new ArrayList<>();
        if (eventRepository.getEventById(eventId).isEmpty()) {
            throw new IllegalArgumentException("Event not found with ID: " + eventId);
        }
        try {
            for (String seatNumber : seatNumbers) {
                Optional<StoredSeat> seatOpt = seatRepository.getSeat(eventId, seatNumber);

                if (seatOpt.isEmpty() || seatOpt.get().getSeatStatus() == SeatStatus.BOOKED) {
                    log.warn("Seat {} for event {} is already confirmed (BOOKED).", seatNumber, eventId);
                    throw new RuntimeException(String.format("Seat %s is already booked.", seatNumber));
                }
            }

            // --- Phase 2: Aerospike Lock Acquisition (Concurrency Control) ---
            for (String seatNumber : seatNumbers) {
                boolean lockAcquired = lockingService.acquireLock(
                        eventId,
                        seatNumber,userId
                );
                if (lockAcquired) {
                    successfullyLockedSeats.add(seatNumber);
                } else {
                    log.warn("Seat {} for event {} is currently locked by another user.", seatNumber, eventId);
                    throw new RuntimeException(String.format("Seat %s is currently reserved.", seatNumber));
                }
            }

            StoredBooking newBooking = StoredBooking.builder() // Assumed builder pattern
                    .bookingId(request.getSessionId())
                    .userId(userId)
                    .eventId(eventId)
                    .seatNumbers(seatNumbers)
                    .bookingStatus(BookingStatus.PENDING)
                    .build();

            bookingRepository.writeBooking(newBooking);
            log.info("Tentative booking created for user {} for event {}.",
                    userId, eventId);
            return newBooking;

        } catch (RuntimeException e) {
            log.info("Rolling back acquired locks due to seat unavailability or error.");
            successfullyLockedSeats.forEach(seatNumber ->
                    lockingService.releaseLock(eventId, seatNumber)
            );
            throw e;
        }
    }

    public StoredBooking confirmBooking(final PaymentDetails paymentDetails){
        final String bookingId = paymentDetails.getBookingId();

        StoredBooking booking = bookingRepository.getBookingById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));

        final String eventId = booking.getEventId();
        final List<String> seatNumbers = booking.getSeatNumbers();

        // 2. Handle Payment Status
        switch (paymentDetails.getPaymentStatus()) {
            case SUCCESS:
                log.info("Payment SUCCESS for booking {}. Finalizing booking and releasing locks.", bookingId);

                // Finalize Seats and Release Locks
                for (String seatNumber : seatNumbers) {
                    seatRepository.updateSeatStatus(eventId, seatNumber, SeatStatus.BOOKED);
                    lockingService.releaseLock(eventId, seatNumber); // Release the Aerospike lock
                }

                // Update Booking Status
                booking.setBookingStatus(BookingStatus.SUCCESS);
                bookingRepository.writeBooking(booking);
                break;

            case DELAYED:
                if (paymentDetails.getSlaInSeconds() <= 0) {
                    log.warn("Payment PENDING for booking {}, but invalid SLA provided. Skipping TTL update.", bookingId);
                    break;
                }

                for (String seatNumber : seatNumbers) {
                    lockingService.updateLockTtl(eventId, seatNumber, paymentDetails.getSlaInSeconds());
                }
                break;

            case FAILED:
                log.warn("Payment FAILED for booking {}. Releasing locks and making seats AVAILABLE.", bookingId);
                for (String seatNumber : seatNumbers) {
                    seatRepository.updateSeatStatus(eventId, seatNumber, SeatStatus.AVAILABLE);
                    lockingService.releaseLock(eventId, seatNumber); // Release the Aerospike lock
                }

                booking.setBookingStatus(BookingStatus.FAILED);
                bookingRepository.writeBooking(booking);

                throw new RuntimeException("Payment failed. Booking " + bookingId + " cancelled.");
        }
        StoredBooking finalBooking = bookingRepository.getBookingById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));
        return finalBooking;
    }

}
