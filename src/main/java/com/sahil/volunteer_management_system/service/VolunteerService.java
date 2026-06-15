package com.sahil.volunteer_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sahil.volunteer_management_system.entity.Volunteer;
import com.sahil.volunteer_management_system.repository.VolunteerRepository;

@Service
public class VolunteerService {
    
    private final VolunteerRepository volunteerRepository;

    public VolunteerService(VolunteerRepository volunteerRepository){
        this.volunteerRepository=volunteerRepository;
    }

    public Volunteer saveVolunteer(Volunteer volunteer){
        return volunteerRepository.save(volunteer);
    }

    public List<Volunteer> getAllVolunteers(){
        return volunteerRepository.findAll();
    }

    public Volunteer getVolunteerById(long id){
        return volunteerRepository.findById(id).orElse(null);
    }

    public void deleteVolunteer(Long id){
        volunteerRepository.deleteById(id);
    }

    public List<Volunteer> searchVolunteer(String Name){
        return volunteerRepository.findByNameContainingIgnoreCase(Name);
    }

    public long getActiveVolunteers() {
        return volunteerRepository.countByStatus("ACTIVE");
    }
}
