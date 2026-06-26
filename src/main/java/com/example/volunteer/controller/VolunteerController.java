package com.example.volunteer.controller;

import com.example.volunteer.dto.VolunteerRequestDTO;
import com.example.volunteer.entity.Volunteer;
import com.example.volunteer.service.VolunteerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/volunteer")
public class VolunteerController {

    private VolunteerService service;

    public VolunteerController(VolunteerService service){
        this.service = service;
    }



    @PostMapping
    void registerVolunteer(@Valid @RequestBody VolunteerRequestDTO volunteer){
       service.createVolunteer(volunteer);
    }

    @GetMapping
    List<Volunteer> getVolunteers(){
      return  service.getVolunteers();
    }


    @GetMapping("/{id}")
    Volunteer getVolunteerById(@PathVariable Long id){
      return  service.getVolunteerById(id);

    }

    @DeleteMapping("/{id}")
    void deleteVolunteer(@PathVariable Long id){
        service.deleteVolunteer(id);
    }


}
