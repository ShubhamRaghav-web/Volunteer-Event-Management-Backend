package com.example.volunteer.controller;

import com.example.volunteer.dto.UserDto;
import com.example.volunteer.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("api/user")
@AllArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/signup")
    public void creatUser(@Valid @RequestBody UserDto dto ){
    service.createUser(dto);
    }


    @PostMapping("/login")
    public String authUser(@Valid @RequestBody UserDto dto) throws NoSuchAlgorithmException {
       return service.authUser(dto);
    }




}
