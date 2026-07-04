package com.knot.knot.controller;

import com.knot.knot.dto.EventDto;
import com.knot.knot.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@Tag(name = "Event Management", description = "APIs for Event Management")
public class EventController {

    @Autowired
    private EventService eventService;

    // ================= CREATE EVENT =================

    @Operation(summary = "Create Event")
    @PreAuthorize("hasAnyRole('ADMIN','COORDINATOR')")
    @PostMapping
    public EventDto createEvent(@Valid @RequestBody EventDto eventDto) {

        return eventService.createEvent(eventDto);
    }

    // ================= GET ALL EVENTS =================

    @Operation(summary = "Get All Events")
    @GetMapping
    public List<EventDto> getAllEvents() {

        return eventService.getAllEvents();
    }

    // ================= PAGINATION =================

    @Operation(summary = "Get Events With Pagination")
    @GetMapping("/page")
    public Page<EventDto> getAllEventsPage(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "eventDate") String sortBy,

            @RequestParam(defaultValue = "asc") String sortDir) {

        return eventService.getAllEvents(page, size, sortBy, sortDir);
    }

    // ================= GET EVENT =================

    @Operation(summary = "Get Event By Id")
    @GetMapping("/{id}")
    public EventDto getEventById(@PathVariable Long id) {

        return eventService.getEventById(id);
    }

    // ================= UPDATE EVENT =================

    @Operation(summary = "Update Event")
    @PreAuthorize("hasAnyRole('ADMIN','COORDINATOR')")
    @PutMapping("/{id}")
    public EventDto updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventDto eventDto) {

        return eventService.updateEvent(id, eventDto);
    }

    // ================= DELETE EVENT =================

    @Operation(summary = "Delete Event")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id) {

        eventService.deleteEvent(id);

        return "Event Deleted Successfully";
    }

    // ================= SEARCH =================

    @Operation(summary = "Search Event By Title")
    @GetMapping("/search")
    public List<EventDto> searchEvents(
            @RequestParam String title) {

        return eventService.searchEvents(title);
    }

    // ================= CATEGORY =================

    @Operation(summary = "Get Events By Category")
    @GetMapping("/category/{category}")
    public List<EventDto> getEventsByCategory(
            @PathVariable String category) {

        return eventService.getEventsByCategory(category);
    }

    // ================= STATUS =================

    @Operation(summary = "Get Events By Status")
    @GetMapping("/status/{status}")
    public List<EventDto> getEventsByStatus(
            @PathVariable String status) {

        return eventService.getEventsByStatus(status);
    }

    // ================= COLLEGE =================

    @Operation(summary = "Get Events By College")
    @GetMapping("/college/{collegeId}")
    public List<EventDto> getEventsByCollege(
            @PathVariable Long collegeId) {

        return eventService.getEventsByCollege(collegeId);
    }

    // ================= FREE EVENTS =================

    @Operation(summary = "Get Free Events")
    @GetMapping("/free")
    public List<EventDto> getFreeEvents() {

        return eventService.getFreeEvents();
    }

    // ================= PAID EVENTS =================

    @Operation(summary = "Get Paid Events")
    @GetMapping("/paid")
    public List<EventDto> getPaidEvents() {

        return eventService.getPaidEvents();
    }
}