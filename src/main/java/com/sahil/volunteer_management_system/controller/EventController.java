package com.sahil.volunteer_management_system.controller;

import com.sahil.volunteer_management_system.entity.Event;
import com.sahil.volunteer_management_system.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public String getAllEvents(Model model) {

        model.addAttribute(
                "events",
                eventService.getAllEvents());

        return "events";
    }

    @GetMapping("/add")
    public String showAddEventForm(Model model) {

        model.addAttribute(
                "event",
                new Event());

        return "add-event";
    }

    @PostMapping("/save")
    public String saveEvent(
            @ModelAttribute Event event) {

        eventService.saveEvent(event);

        return "redirect:/events";
    }

    @GetMapping("/delete/{id}")
    public String deleteEvent(
            @PathVariable Long id) {

        eventService.deleteEvent(id);

        return "redirect:/events";
    }
}