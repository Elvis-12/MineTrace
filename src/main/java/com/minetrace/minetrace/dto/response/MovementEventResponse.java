package com.minetrace.minetrace.dto.response;

import com.minetrace.minetrace.enums.MovementEventType;

import java.time.OffsetDateTime;

public class MovementEventResponse {

    private Long id;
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
