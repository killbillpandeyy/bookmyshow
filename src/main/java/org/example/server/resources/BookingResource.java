package org.example.server.resources;


import io.dropwizard.hibernate.UnitOfWork;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.AllArgsConstructor;
import org.example.core.services.BookingService;
import org.example.core.stored.StoredBooking;
import org.example.models.requests.EventBookingRequest;
import org.example.models.requests.PaymentDetails;

@Path("/v1/booking")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@AllArgsConstructor(onConstructor_ = @Inject)
public class BookingResource {
    private final BookingService bookingService;

    @POST
    @Path("/create/")
    @UnitOfWork
    public StoredBooking createBooking(
            final @HeaderParam("X-USER_ID") String userId , // Assuming gateway injects userId from JWT
            final @Valid @NotNull EventBookingRequest eventBookingRequest){
        return this.bookingService.createBooking(userId, eventBookingRequest);

    }

    @POST
    @Path("/confirm")
    @UnitOfWork
    public StoredBooking confirmBooking(
            final @Valid @NotNull PaymentDetails paymentDetails){
        return this.bookingService.confirmBooking(paymentDetails);
    }

}
