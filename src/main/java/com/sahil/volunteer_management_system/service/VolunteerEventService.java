package com.sahil.volunteer_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sahil.volunteer_management_system.entity.VolunteerEvent;
import com.sahil.volunteer_management_system.repository.VolunteerEventRepository;

@Service
public class VolunteerEventService {

    private final VolunteerEventRepository volunteerEventRepository;

    public VolunteerEventService(
            VolunteerEventRepository volunteerEventRepository) {

        this.volunteerEventRepository =
                volunteerEventRepository;
    }

    public VolunteerEvent saveAssignment(
            VolunteerEvent assignment) {

        return volunteerEventRepository.save(
                assignment);
    }

    public List<VolunteerEvent> getAllAssignments() {

        return volunteerEventRepository.findAll();
    }

    public VolunteerEvent getAssignmentById(Long id) {
        return volunteerEventRepository
            .findById(id)
            .orElseThrow();
    }

    public long getAttendanceCount(Long volunteerId) {
        return volunteerEventRepository.findByVolunteerId(volunteerId)
                .stream()
                .filter(a ->"PRESENT".equals(a.getAttendanceStatus()))
                .count();
    }
}
