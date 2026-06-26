package com.example.volunteer.dto;

import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter

public class VolunteerRequestDTO {

    @NotBlank(message = "Enter a valid Name!")
    private String name;

    @Email(message ="Enter a valid email!")
    private String email;


    private int phone;

    private String address;
    private String skills;
}
