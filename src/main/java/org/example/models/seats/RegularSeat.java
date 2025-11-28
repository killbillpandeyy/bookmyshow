package org.example.models.seats;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import org.example.models.enums.SeatType;

public class RegularSeat extends Seat{

    public RegularSeat() {
        super();
        setSeatType(SeatType.REGULAR);
    }

    @JsonCreator
    @Builder
    protected RegularSeat(
            @JsonProperty("price") Long price,
            @JsonProperty("seatNumber") String seatNumber) {
        super(SeatType.REGULAR, price, seatNumber);
    }
}
