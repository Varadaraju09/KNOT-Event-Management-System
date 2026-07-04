package com.knot.knot.service;

import com.knot.knot.dto.UserDto;
import com.knot.knot.entity.User;

public class UserMapper {

    public static User toEntity(UserDto dto) {

        User user = new User();

        user.setId(dto.getId());
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(dto.getRole());

        return user;
    }

    public static UserDto toDto(User user) {

        UserDto dto = new UserDto();

        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setRole(user.getRole());

        if (user.getCollege() != null) {
            dto.setCollegeId(user.getCollege().getId());
        }

        return dto;
    }
}