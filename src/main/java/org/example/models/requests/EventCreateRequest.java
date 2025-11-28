package org.example.models.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.models.enums.EventType;
import org.example.models.seats.Seat;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventCreateRequest {
    private EventType eventType;
    @NotBlank
    private String venue;
    @NotNull
    private List<Seat> seatsList;
}
