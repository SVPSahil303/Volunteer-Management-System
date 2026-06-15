package com.sahil.volunteer_management_system.controller;

import com.sahil.volunteer_management_system.service.EventService;
import com.sahil.volunteer_management_system.service.VolunteerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final VolunteerService volunteerService;
    private final EventService eventService;

    public DashboardController(
            VolunteerService volunteerService,
            EventService eventService) {

        this.volunteerService = volunteerService;
        this.eventService = eventService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute(
                "totalVolunteers",
                volunteerService.getAllVolunteers().size());

        model.addAttribute(
                "totalEvents",
                eventService.getAllEvents().size());

        model.addAttribute(
                "activeVolunteers",
                volunteerService.getActiveVolunteers());

        return "dashboard";
    }
}