package com.example.volunteer.service;

import com.example.volunteer.dto.VolunteerRequestDTO;
import com.example.volunteer.entity.Volunteer;
import com.example.volunteer.mapper.VolunteerMapper;
import com.example.volunteer.repository.VolunteerRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VolunteerService {


    private VolunteerRepo repo;
    public VolunteerService(VolunteerRepo repo){
        this.repo = repo;
    }


    public void createVolunteer(VolunteerRequestDTO volunteer) {

         repo.save( VolunteerMapper.toEntity(volunteer));
    }

    public List<Volunteer> getVolunteers() {
       return repo.findAll();
    }

    public Volunteer getVolunteerById(Long id) {
       return repo.findById(id)
               .orElseThrow(() -> new RuntimeException("not found"));
    }

    public void deleteVolunteer(Long id) {
        repo.deleteById(id);
    }
}
