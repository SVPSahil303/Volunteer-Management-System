package com.sahil.volunteer_management_system.repository;

import com.sahil.volunteer_management_system.entity.VolunteerEvent;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VolunteerEventRepository extends JpaRepository<VolunteerEvent, Long> {

    List<VolunteerEvent> findByAttendanceStatus(String status);

    List<VolunteerEvent> findByVolunteerId(Long volunteerId);
}