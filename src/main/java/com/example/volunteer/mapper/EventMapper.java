package com.example.volunteer.mapper;

import com.example.volunteer.dto.EventDTO;
import com.example.volunteer.entity.Event;

public class EventMapper {

    public static Event toEntity(EventDTO dto){
        Event event = new Event();
        event.setDate(dto.getDate());
        event.setTime(dto.getTime());
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setLocation(dto.getLocation());
        return event;
    }
}
