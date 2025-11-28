package org.example.core.repository;

import org.example.core.stored.StoredSeat;
import org.example.models.enums.SeatStatus;
import java.util.List;
import java.util.Optional;

public interface SeatRepository {

    List<StoredSeat> getAllAvailableSeats(String eventId);

    Optional<StoredSeat> getSeat(String eventId, String seatNumber);

    Optional<StoredSeat> getSeatById(Long id);

    StoredSeat writeSeat(StoredSeat seat);

    boolean updateSeatStatus(String eventId, String seatNumber, SeatStatus status);

    List<StoredSeat> getAllSeatsForEvent(String eventId);
}
