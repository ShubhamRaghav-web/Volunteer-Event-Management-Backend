package com.example.volunteer.service;

import com.example.volunteer.dto.RegisterationDTO;
import com.example.volunteer.entity.Event;
import com.example.volunteer.entity.Volunteer;
import com.example.volunteer.enums.ApplicationStatus;
import com.example.volunteer.mapper.RegisterationMapper;
import com.example.volunteer.repository.EventRepo;
import com.example.volunteer.repository.RegisterationRepo;
import com.example.volunteer.repository.VolunteerRepo;
import org.springframework.stereotype.Service;

@Service
public class RegisterationService {

    private RegisterationRepo repo;
    private VolunteerRepo volunteerRepo;
    private EventRepo eventRepo;

    public RegisterationService(RegisterationRepo repo, VolunteerRepo volunteerRepo, EventRepo event) {
        this.repo = repo;
        this.volunteerRepo = volunteerRepo;
        this.eventRepo = event;
    }


    public void register(RegisterationDTO dto) {
        Volunteer volunteer = volunteerRepo.findById(dto.getVolunteer_id())
                .orElseThrow();

        Event event = eventRepo.findById(dto.getEvent_id())
                .orElseThrow();


        ApplicationStatus status = ApplicationStatus.PENDING;



        repo.save(RegisterationMapper.toEntity(dto,volunteer,event,status));


    }




}
