package com.example.volunteer.controller;

import com.example.volunteer.dto.EventDTO;
import com.example.volunteer.entity.Event;
import com.example.volunteer.service.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/event")
public class EventController {

    EventService service;

    public EventController(EventService service){
        this.service = service;
    }

    @PostMapping
    public void createEvent(@Valid @RequestBody EventDTO event){
          service.createEvent(event);
    }

    @GetMapping
    public List<Event> getEvents(){
       return service.getEvents();
    }

}
