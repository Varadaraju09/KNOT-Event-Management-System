package com.knot.knot.service;

import com.knot.knot.dto.EventDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EventService {

    EventDto createEvent(EventDto eventDto);

    List<EventDto> getAllEvents();

    // Pagination
    Page<EventDto> getAllEvents(int page, int size, String sortBy, String sortDir);

    EventDto getEventById(Long id);

    EventDto updateEvent(Long id, EventDto eventDto);

    void deleteEvent(Long id);

    List<EventDto> searchEvents(String title);

    List<EventDto> getEventsByCategory(String category);

    List<EventDto> getEventsByStatus(String status);

    List<EventDto> getEventsByCollege(Long collegeId);

    List<EventDto> getFreeEvents();

    List<EventDto> getPaidEvents();

}