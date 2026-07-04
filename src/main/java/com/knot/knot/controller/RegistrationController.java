package com.knot.knot.controller;

import com.knot.knot.dto.RegistrationDto;
import com.knot.knot.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    // STUDENT
    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public RegistrationDto registerStudent(@Valid @RequestBody RegistrationDto registrationDto) {

        return registrationService.registerStudent(registrationDto);
    }

    // ADMIN & COORDINATOR
    @PreAuthorize("hasAnyRole('ADMIN','COORDINATOR')")
    @GetMapping
    public List<RegistrationDto> getAllRegistrations() {

        return registrationService.getAllRegistrations();
    }

    // ADMIN & COORDINATOR
    @PreAuthorize("hasAnyRole('ADMIN','COORDINATOR')")
    @GetMapping("/{id}")
    public RegistrationDto getRegistrationById(@PathVariable Long id) {

        return registrationService.getRegistrationById(id);
    }

    // STUDENT
    @PreAuthorize("hasRole('STUDENT')")
    @DeleteMapping("/{id}")
    public String cancelRegistration(@PathVariable Long id) {

        registrationService.cancelRegistration(id);

        return "Registration Cancelled Successfully";
    }
}