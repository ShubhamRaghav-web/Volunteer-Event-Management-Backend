package com.example.volunteer.repository;

import com.example.volunteer.entity.Registeration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegisterationRepo extends JpaRepository<Registeration,Long> {

}
