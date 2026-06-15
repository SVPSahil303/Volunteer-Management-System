package com.sahil.volunteer_management_system.repository;

import com.sahil.volunteer_management_system.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository
        extends JpaRepository<Event, Long> {
}