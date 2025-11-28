package org.example.models.seats;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.example.models.enums.SeatType;

public class ReclinerSeat extends Seat{

    public ReclinerSeat() {
        super();
        setSeatType(SeatType.RECLINER);
    }

    @Builder
    @JsonCreator
    protected ReclinerSeat(
                @JsonProperty("price") Long price,
                @JsonProperty("String") String seatNumber) {
        super(SeatType.RECLINER, price, seatNumber);
    }
}
