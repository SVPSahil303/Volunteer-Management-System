package com.sahil.volunteer_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahil.volunteer_management_system.entity.Volunteer;

public interface VolunteerRepository extends JpaRepository<Volunteer,Long> {
    
    List<Volunteer> findByNameContainingIgnoreCase(String name);

    List<Volunteer> findByCityContainingIgnoreCase(String city);

    List<Volunteer> findBySkillsContainingIgnoreCase(String skills);

    long countByStatus(String status);

}
