package com.sahil.volunteer_management_system.controller;

import java.util.List;

import org.springframework.data.domain.Page;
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
    public String getAllVolunteers(@RequestParam(defaultValue = "0") int page,Model model){
        Page<Volunteer> volunteersPage=volunteerService.getVolunteersPages(page);
        model.addAttribute("volunteerPage",volunteersPage);
        model.addAttribute("volunteers", volunteersPage.getContent());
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
            @RequestParam String searchType,
            Model model) {

                List<Volunteer> volunteers;
                switch(searchType){
                    case "city":
                        volunteers=volunteerService.searchByCity(keyword);
                        break;
                    case "skill":
                        volunteers=volunteerService.searchBySkill(keyword);
                        break;
                    default:
                    volunteers = volunteerService.searchByName(keyword);
                }
        model.addAttribute(
                "volunteers",
                volunteers);

        return "volunteers";
    }




}
