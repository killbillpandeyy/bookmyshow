package org.example.models.requests;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class EventBookingRequest {
    @NotNull
    private String sessionId;
    @NotNull
    private String eventId;
    private List<String> seatsList;
}
