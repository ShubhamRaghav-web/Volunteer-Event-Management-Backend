package com.example.volunteer.service;

import com.example.volunteer.dto.EventDTO;
import com.example.volunteer.entity.Event;
import com.example.volunteer.mapper.EventMapper;
import com.example.volunteer.repository.EventRepo;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private EventRepo repo;
    public EventService(EventRepo repo){
        this.repo = repo;
    }


    public void createEvent( EventDTO event) {
        repo.save(EventMapper.toEntity(event));


    }

    public List<Event> getEvents() {
        return repo.findAll();
    }
}
