package com.example.volunteer.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterationDTO {


    @NotNull
   private Long volunteer_id;

    @NotNull
    private Long event_id;

}
