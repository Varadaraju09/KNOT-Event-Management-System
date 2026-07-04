package com.knot.knot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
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

    @ManyToOne
    @JoinColumn(name = "college_id")
    private College college;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}