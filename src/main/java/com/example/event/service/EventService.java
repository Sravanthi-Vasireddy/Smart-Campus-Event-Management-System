package com.example.event.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.event.model.Event;
import com.example.event.repository.EventRepository;

@Service
public class EventService {

    @Autowired
    private EventRepository repo;

    public List<Event> getAllEvents() {
        return repo.findAll();
    }

    public Event saveEvent(Event e) {
        return repo.save(e);
    }
    public void deleteEvent(int id) {
        repo.deleteById(id);
    }
}