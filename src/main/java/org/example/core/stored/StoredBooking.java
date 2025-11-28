package org.example.core.stored;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.models.enums.BookingStatus;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Table(name="bookings")
public class StoredBooking {

    @Id
    @Column(name= "bookingId", nullable = false, unique = true)
    private String bookingId;

    @Column(name= "eventId", nullable = false)
    private String eventId;

    @Column(name= "userId", nullable = false)
    private String userId;

    @Column(name= "booking_status", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private BookingStatus bookingStatus;

    @Lob
    @Column(name= "seatNumbers", nullable = false)
    private List<String> seatNumbers;

}
