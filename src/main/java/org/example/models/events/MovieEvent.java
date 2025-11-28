package org.example.models.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.example.models.enums.EventType;
import org.example.models.enums.SeatType;

import java.util.Map;

public class MovieEvent extends Event{

    private final Map<SeatType, Long> seatTypeCounts;

    @Builder
    public MovieEvent(final String eventId,
                      final String venue,
                      final Map<SeatType, Long> seatTypeCounts){
        super(EventType.MOVIE, venue,eventId);
        this.seatTypeCounts=seatTypeCounts;
    }
}
