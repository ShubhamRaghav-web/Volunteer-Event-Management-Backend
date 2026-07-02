package com.example.volunteer.mapper;

import com.example.volunteer.dto.UserDto;
import com.example.volunteer.entity.User;
import com.example.volunteer.enums.Role;

public class UserMapper {

    public static User toEntity(UserDto dto, Role role){
        User user = new User();
        user.setRole(role);
        user.setPassword(dto.getPassword());
        user.setUsername(dto.getUsername());
        return user;
    }

}
