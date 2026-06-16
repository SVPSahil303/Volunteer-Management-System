package com.sahil.volunteer_management_system.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sahil.volunteer_management_system.entity.Event;
import com.sahil.volunteer_management_system.entity.Volunteer;
import com.sahil.volunteer_management_system.entity.VolunteerEvent;
import com.sahil.volunteer_management_system.service.EventService;
import com.sahil.volunteer_management_system.service.VolunteerEventService;
import com.sahil.volunteer_management_system.service.VolunteerService;

@Controller
@RequestMapping("/assignments")
public class AssignmentController {

    private final VolunteerService volunteerService;
    private final EventService eventService;
    private final VolunteerEventService volunteerEventService;

    public AssignmentController(
            VolunteerService volunteerService,
            EventService eventService,
            VolunteerEventService volunteerEventService) {

        this.volunteerService = volunteerService;
        this.eventService = eventService;
        this.volunteerEventService =
                volunteerEventService;
    }

    @GetMapping
    public String showAssignments(
            Model model) {

        model.addAttribute(
                "volunteers",
                volunteerService.getAllVolunteers());

        model.addAttribute(
                "events",
                eventService.getAllEvents());

        model.addAttribute(
                "assignments",
                volunteerEventService
                        .getAllAssignments());

        model.addAttribute(
                "assignment",
                new VolunteerEvent());

        return "assignments";
    }

    @PostMapping("/save")
    public String saveAssignment(

            @RequestParam Long volunteerId,

            @RequestParam Long eventId) {

        Volunteer volunteer =
                volunteerService
                        .getVolunteerById(volunteerId);

        Event event =
                eventService
                        .getEventById(eventId);

        VolunteerEvent assignment =
                new VolunteerEvent();

        assignment.setVolunteer(volunteer);

        assignment.setEvent(event);
        assignment.setAttendanceStatus("PENDING");

        assignment.setAssignedDate(
                LocalDate.now());

        volunteerEventService
                .saveAssignment(assignment);

        return "redirect:/assignments";
    }

    @GetMapping("/attendance/{id}/{status}")
    public String updateAttendance(

            @PathVariable Long id,

            @PathVariable String status) {

        VolunteerEvent assignment =
                volunteerEventService
                        .getAssignmentById(id);

        assignment.setAttendanceStatus(status);

        volunteerEventService
                .saveAssignment(assignment);

        return "redirect:/assignments";
    }
}
