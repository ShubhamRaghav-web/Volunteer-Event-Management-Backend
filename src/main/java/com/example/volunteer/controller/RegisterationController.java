package com.example.volunteer.controller;

import com.example.volunteer.dto.RegisterationDTO;
import com.example.volunteer.service.RegisterationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/register")
public class RegisterationController {

    private RegisterationService service;
    public RegisterationController(RegisterationService service){
        this.service = service;
    }
    @PostMapping
    public void register(@Valid @RequestBody RegisterationDTO dto){
        service.register(dto);

    }

}
