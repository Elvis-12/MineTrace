package com.minetrace.minetrace.controller;

import com.minetrace.minetrace.service.MovementEventService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movements")
public class MovementEventController {

    private final MovementEventService movementEventService;

    public MovementEventController(MovementEventService movementEventService) {
        this.movementEventService = movementEventService;
    }
}
