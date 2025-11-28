package org.example.core.services;

import org.example.core.stored.StoredBooking;
import org.example.models.requests.EventBookingRequest;
import org.example.models.requests.PaymentDetails;

public interface BookingService {
    StoredBooking createBooking(final String userId, final EventBookingRequest eventBookingRequest);
    StoredBooking confirmBooking(final PaymentDetails paymentDetails);
}
