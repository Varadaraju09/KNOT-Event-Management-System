package com.knot.knot.service.impl;

import com.knot.knot.dto.RegistrationDto;
import com.knot.knot.entity.Event;
import com.knot.knot.entity.Registration;
import com.knot.knot.entity.User;
import com.knot.knot.exception.ResourceNotFoundException;
import com.knot.knot.mapper.RegistrationMapper;
import com.knot.knot.repository.EventRepository;
import com.knot.knot.repository.RegistrationRepository;
import com.knot.knot.repository.UserRepository;
import com.knot.knot.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Override
    public RegistrationDto registerStudent(RegistrationDto dto) {

        User student = userRepository.findById(dto.getStudentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        Event event = eventRepository.findById(dto.getEventId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        registrationRepository
                .findByStudentIdAndEventId(student.getId(), event.getId())
                .ifPresent(r -> {
                    throw new RuntimeException("Student already registered.");
                });

        if (event.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available.");
        }

        Registration registration = new Registration();

        registration.setStudent(student);
        registration.setEvent(event);

        registration.setRegistrationDate(LocalDateTime.now());
        registration.setStatus("REGISTERED");
        registration.setPaymentStatus("PENDING");
        registration.setAttendanceMarked(false);
        registration.setCertificateIssued(false);

        event.setAvailableSeats(event.getAvailableSeats() - 1);
        eventRepository.save(event);

        Registration saved = registrationRepository.save(registration);

        return RegistrationMapper.toDto(saved);
    }

    @Override
    public List<RegistrationDto> getAllRegistrations() {

        return registrationRepository.findAll()
                .stream()
                .map(RegistrationMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public RegistrationDto getRegistrationById(Long id) {

        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registration not found"));

        return RegistrationMapper.toDto(registration);
    }

    @Override
    public void cancelRegistration(Long id) {

        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registration not found"));

        Event event = registration.getEvent();

        event.setAvailableSeats(event.getAvailableSeats() + 1);

        eventRepository.save(event);

        registrationRepository.delete(registration);
    }
}