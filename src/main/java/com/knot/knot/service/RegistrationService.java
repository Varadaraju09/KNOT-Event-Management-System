package com.knot.knot.service;

import com.knot.knot.dto.RegistrationDto;

import java.util.List;

public interface RegistrationService {

    RegistrationDto registerStudent(RegistrationDto registrationDto);

    List<RegistrationDto> getAllRegistrations();

    RegistrationDto getRegistrationById(Long id);

    void cancelRegistration(Long id);

}