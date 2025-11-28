package org.example.core.stored;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.models.enums.SeatStatus;
import org.example.models.enums.SeatType;

@Entity
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Table(name="seats", indexes={
        @Index(name="idx_event_id", columnList = "event_id")
})
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class StoredSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "event_id", nullable = false)
    private String eventId;

    @Column(name= "seat_number", nullable = false)
    private String seatNumber;

    @Column(name= "price", nullable = false)
    private Long price;

    @Column(name= "seat_type", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private SeatType seatType;

    @Column(name= "seat_status", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private SeatStatus seatStatus;
}
