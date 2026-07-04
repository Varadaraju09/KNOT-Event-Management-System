package com.knot.knot.mapper;

import com.knot.knot.dto.RegistrationDto;
import com.knot.knot.entity.Registration;

public class RegistrationMapper {

    public static Registration toEntity(RegistrationDto dto) {

        Registration registration = new Registration();

        registration.setId(dto.getId());
        registration.setRegistrationDate(dto.getRegistrationDate());
        registration.setStatus(dto.getStatus());
        registration.setPaymentStatus(dto.getPaymentStatus());
        registration.setAttendanceMarked(dto.getAttendanceMarked());
        registration.setCertificateIssued(dto.getCertificateIssued());

        return registration;
    }

    public static RegistrationDto toDto(Registration registration) {

        RegistrationDto dto = new RegistrationDto();

        dto.setId(registration.getId());
        dto.setRegistrationDate(registration.getRegistrationDate());
        dto.setStatus(registration.getStatus());
        dto.setPaymentStatus(registration.getPaymentStatus());
        dto.setAttendanceMarked(registration.getAttendanceMarked());
        dto.setCertificateIssued(registration.getCertificateIssued());

        if (registration.getStudent() != null) {
            dto.setStudentId(registration.getStudent().getId());
        }

        if (registration.getEvent() != null) {
            dto.setEventId(registration.getEvent().getId());
        }

        return dto;
    }
}