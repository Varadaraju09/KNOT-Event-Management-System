package com.knot.knot.service.impl;

import com.knot.knot.dto.DashboardDto;
import com.knot.knot.repository.CollegeRepository;
import com.knot.knot.repository.EventRepository;
import com.knot.knot.repository.RegistrationRepository;
import com.knot.knot.repository.UserRepository;
import com.knot.knot.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private CollegeRepository collegeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Override
    public DashboardDto getDashboard() {

        DashboardDto dashboard = new DashboardDto();

        dashboard.setTotalColleges(collegeRepository.count());
        dashboard.setTotalUsers(userRepository.count());
        dashboard.setTotalEvents(eventRepository.count());
        dashboard.setTotalRegistrations(registrationRepository.count());

        dashboard.setUpcomingEvents(
                eventRepository.countByStatus("UPCOMING"));

        dashboard.setOngoingEvents(
                eventRepository.countByStatus("ONGOING"));

        dashboard.setCompletedEvents(
                eventRepository.countByStatus("COMPLETED"));

        return dashboard;
    }
}