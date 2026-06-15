package com.sahil.volunteer_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sahil.volunteer_management_system.entity.Volunteer;
import com.sahil.volunteer_management_system.service.VolunteerService;

@Controller
@RequestMapping("/volunteers")
public class VolunteerController {
    
    private final VolunteerService volunteerService;

    public VolunteerController(VolunteerService volunteerService){
        this.volunteerService=volunteerService;
    }

    @GetMapping
    public String getAllVolunteers(Model model){
        model.addAttribute(
            "volunteers", 
            volunteerService.getAllVolunteers()
        );
        
        return "volunteers";
    }

    @GetMapping("/add")
    public String showAddform(Model model){
        model.addAttribute(
            "volunteer", 
            new Volunteer()
        );
        return "add-volunteer";
    }

    @PostMapping("/save")
    public String saveVolunteer(@ModelAttribute Volunteer volunteer){
        volunteerService.saveVolunteer(volunteer);

        return "redirect:/volunteers";
    }
}
