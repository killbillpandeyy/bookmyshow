package org.example.server.resources;


import io.dropwizard.hibernate.UnitOfWork;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.AllArgsConstructor;
import org.example.core.services.EventsService;
import org.example.core.stored.StoredEvent;
import org.example.core.stored.StoredSeat;
import org.example.models.requests.EventCreateRequest;

import java.util.List;

@Path("/v1/event")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@AllArgsConstructor(onConstructor_ = @Inject)
public class EventsResource {
    private final EventsService eventsService;

    @POST
    @Path("/create")
    @UnitOfWork
    public String createEvent(@Valid @NotNull final EventCreateRequest eventCreateRequest){
        return this.eventsService.createEvent(eventCreateRequest);
    }

    @GET
    @Path("/{eventId}")
    @UnitOfWork
    public StoredEvent getEvent(@PathParam("eventId") final String eventId){
        return this.eventsService.getEvent(eventId);
    }


    @GET
    @Path("/seats/{eventId}")
    @UnitOfWork
    public List<StoredSeat> getSeats(
            final @PathParam("eventId") String eventId){
        return this.eventsService.getSeats(eventId);
    }
}
