package com.sahil.volunteer_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sahil.volunteer_management_system.entity.Event;
import com.sahil.volunteer_management_system.repository.EventRepository;

@Service
public class EventService {
    
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository){
        this.eventRepository=eventRepository;
    }

    public Event saveEvent(Event event){
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }

    public void deleteEvent(long id){
        eventRepository.deleteById(id);
    }

    public Event getEventById(Long id) {
       return eventRepository.findById(id).orElse(null);
    }
}
