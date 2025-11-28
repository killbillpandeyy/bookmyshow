package org.example.core.stored;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.models.enums.EventType;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="events")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class StoredEvent{
    @Id
    @Column(name= "eventId", unique = true)
    private String eventId;

    @Column(name= "venue", nullable = false)
    private String venue;

    @Column(name= "event_type", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private EventType eventType;

}
