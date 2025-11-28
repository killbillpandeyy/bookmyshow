package org.example.models.seats;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.models.enums.SeatType;

@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "seatType",visible = true
)
@JsonSubTypes({@JsonSubTypes.Type(
        value = ReclinerSeat.class,
        name="RECLINER"
),
@JsonSubTypes.Type(
        value = RegularSeat.class,
        name="REGULAR"
)})
@NoArgsConstructor
@AllArgsConstructor
public abstract class Seat {
    private SeatType seatType;
    private Long price;
    private String seatNumber;

}
