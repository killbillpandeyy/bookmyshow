package org.example.models.requests;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.models.enums.PaymentStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentDetails {
    @NotNull
    private String sessionId;
    @NotNull
    private String transactionReference;
    @NotNull
    private String paymentReference;
    @NotNull
    private PaymentStatus paymentStatus;
    private int slaInSeconds; // -1 in case of terminal states(FAILED/SUCCESS)
}
