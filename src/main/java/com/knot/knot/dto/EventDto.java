package com.knot.knot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventDto {

    private Long id;

    private String title;

    private String description;

    private String category;

    private String venue;

    private LocalDate eventDate;

    private LocalTime eventTime;

    private Integer capacity;

    private Integer availableSeats;

    private Double registrationFee;

    private String mode;

    private String organizer;

    private String contactEmail;

    private Boolean registrationOpen;

    private String status;

    private String poster;

    private Long collegeId;

    private Long createdBy;
}