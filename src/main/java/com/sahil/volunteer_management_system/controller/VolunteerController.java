package com.sahil.volunteer_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sahil.volunteer_management_system.entity.Volunteer;
import com.sahil.volunteer_management_system.service.VolunteerService;

import jakarta.validation.Valid;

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
    public String saveVolunteer(@Valid @ModelAttribute Volunteer volunteer, BindingResult result){
        
        if(result.hasErrors()){
            return "add-volunteer";
        }
        volunteerService.saveVolunteer(volunteer);

        return "redirect:/volunteers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id,Model model){
        Volunteer volunteer=volunteerService.getVolunteerById(id);
        model.addAttribute("volunteer",volunteer);
        return "edit-volunteer";
    }

    @PostMapping("/update")
    public String updateVolunteer(@ModelAttribute Volunteer volunteer) {

        volunteerService.saveVolunteer(volunteer);

        return "redirect:/volunteers";
    }

    @GetMapping("/delete/{id}")
    public String deleteVolunteer(@PathVariable Long id) {

        volunteerService.deleteVolunteer(id);

        return "redirect:/volunteers";
    }

    @GetMapping("/search")
    public String searchVolunteer(
            @RequestParam String keyword,
            Model model) {

        model.addAttribute(
                "volunteers",
                volunteerService.searchVolunteer(keyword));

        return "volunteers";
    }




}
