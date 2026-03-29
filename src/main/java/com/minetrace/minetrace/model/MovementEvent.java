package com.minetrace.minetrace.model;

import com.minetrace.minetrace.enums.MovementEventType;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "movement_events")
public class MovementEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "batch_id")
    private MineralBatch batch;

    @Enumerated(EnumType.STRING)
    private MovementEventType type;

    private String fromLocation;

    private String toLocation;

    private OffsetDateTime eventTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MineralBatch getBatch() {
        return batch;
    }

    public void setBatch(MineralBatch batch) {
        this.batch = batch;
    }

    public MovementEventType getType() {
        return type;
    }

    public void setType(MovementEventType type) {
        this.type = type;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }

    public OffsetDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(OffsetDateTime eventTime) {
        this.eventTime = eventTime;
    }
}
