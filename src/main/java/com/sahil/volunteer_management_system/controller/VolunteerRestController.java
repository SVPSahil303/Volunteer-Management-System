package com.sahil.volunteer_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sahil.volunteer_management_system.entity.Volunteer;
import com.sahil.volunteer_management_system.service.VolunteerService;

@RestController
@RequestMapping("/api/volunteers")
public class VolunteerRestController {

    private final VolunteerService volunteerService;

    public VolunteerRestController(
            VolunteerService volunteerService) {

        this.volunteerService = volunteerService;
    }

    @GetMapping
    public List<Volunteer> getAll() {
        return volunteerService
                .getAllVolunteers();
    }

    @GetMapping("/{id}")
    public Volunteer getVolunteer(@PathVariable Long id){
        return volunteerService
                .getVolunteerById(id);
    }

    @PostMapping
    public Volunteer save(
            @RequestBody Volunteer volunteer){
        System.out.println("REST API HIT");
        return volunteerService
                .saveVolunteer(volunteer);
    }

    @PutMapping("/{id}")
    public Volunteer updateVolunteer(
            @PathVariable Long id,
            @RequestBody Volunteer volunteer) {

        volunteer.setId(id);
        return volunteerService
                .saveVolunteer(volunteer);
    }

    @DeleteMapping("/{id}")
    public String deleteVolunteer(
            @PathVariable Long id) {

        volunteerService.deleteVolunteer(id);

        return "Volunteer Deleted Successfully";
    }
}
