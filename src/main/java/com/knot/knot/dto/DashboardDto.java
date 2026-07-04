package com.knot.knot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDto {

    private long totalColleges;

    private long totalUsers;

    private long totalEvents;

    private long totalRegistrations;

    private long upcomingEvents;

    private long ongoingEvents;

    private long completedEvents;

}