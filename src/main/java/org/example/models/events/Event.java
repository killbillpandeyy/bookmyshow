package org.example.models.events;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;
import org.example.models.enums.EventType;


@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "eventType",visible = true
)
@JsonSubTypes({@JsonSubTypes.Type(
        value = MovieEvent.class,
        name="Movie"
)})
public abstract class Event {
    private final EventType eventType;
    private final String venue;
    private final String eventId;

    protected Event(final EventType eventType,
                    final String venue,
                    final String eventId){
        this.eventId=eventId;
        this.eventType=eventType;
        this.venue=venue;
    }

}
