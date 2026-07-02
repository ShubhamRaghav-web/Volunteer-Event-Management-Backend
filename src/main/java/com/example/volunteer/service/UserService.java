package com.example.volunteer.service;

import com.example.volunteer.dto.UserDto;
import com.example.volunteer.enums.Role;
import com.example.volunteer.mapper.UserMapper;
import com.example.volunteer.repository.UserRepo;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;

@Service
@AllArgsConstructor
public class UserService {

     private final UserRepo repo;
     private final AuthenticationManager authenticationManager;
     private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
     private final JWTService jwtService;


    public void createUser( UserDto dto) {
        Role role = Role.VOLUNTEER;
        dto.setPassword(encoder.encode(dto.getPassword()));


        repo.save(UserMapper.toEntity(dto,role));


    }


    public String authUser(UserDto dto) throws NoSuchAlgorithmException {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtService.getToken(dto.getUsername());
        }
        return "unAutherised";
    }
}
