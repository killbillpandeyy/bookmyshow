package org.example.core.services;

import org.example.models.requests.EventBookingRequest;
import org.example.models.requests.PaymentDetails;

public interface BookingService {
    void createBooking(final String userId, final EventBookingRequest eventBookingRequest);
    void confirmBooking(final PaymentDetails paymentDetails);
}
