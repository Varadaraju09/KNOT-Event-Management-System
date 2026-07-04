package com.knot.knot.controller;

import com.knot.knot.dto.DashboardDto;
import com.knot.knot.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public DashboardDto getDashboard() {

        return dashboardService.getDashboard();
    }
}