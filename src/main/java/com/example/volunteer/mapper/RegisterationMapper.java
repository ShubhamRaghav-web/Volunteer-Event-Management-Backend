package com.example.volunteer.mapper;

import com.example.volunteer.dto.RegisterationDTO;
import com.example.volunteer.entity.Event;
import com.example.volunteer.entity.Registeration;
import com.example.volunteer.entity.Volunteer;
import com.example.volunteer.enums.ApplicationStatus;

public class RegisterationMapper {

 public static Registeration toEntity(RegisterationDTO dto, Volunteer volunteer, Event event, ApplicationStatus status){
  Registeration registeration = new Registeration();
  registeration.setVolunteer(volunteer);
  registeration.setEvent(event);
  registeration.setStatus(status);

return registeration;
  }

}
