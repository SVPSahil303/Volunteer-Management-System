package com.sahil.volunteer_management_system.controller;

import com.sahil.volunteer_management_system.entity.Event;
import com.sahil.volunteer_management_system.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventRestController {

    private final EventService eventService;

    public EventRestController(
            EventService eventService) {

        this.eventService = eventService;
    }

    @GetMapping
    public List<Event> getAllEvents() {

        return eventService.getAllEvents();
    }
}