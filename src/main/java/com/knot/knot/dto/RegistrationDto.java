package com.knot.knot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationDto {

    private Long id;

    private Long studentId;

    private Long eventId;

    private LocalDateTime registrationDate;

    private String status;

    private String paymentStatus;

    private Boolean attendanceMarked;

    private Boolean certificateIssued;
}