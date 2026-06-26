package com.example.volunteer.mapper;

import com.example.volunteer.dto.VolunteerRequestDTO;
import com.example.volunteer.entity.Volunteer;

public class VolunteerMapper {
     public static Volunteer toEntity(VolunteerRequestDTO dto){
         Volunteer volunteer = new Volunteer();

         volunteer.setName(dto.getName());
         volunteer.setEmail(dto.getEmail());
         volunteer.setSkills(dto.getSkills());
         volunteer.setPhone(dto.getPhone());
         volunteer.setAddress(dto.getAddress());
    return volunteer;
     }

}
