package com.knot.knot.service.impl;

import com.knot.knot.dto.EventDto;
import com.knot.knot.entity.College;
import com.knot.knot.entity.Event;
import com.knot.knot.entity.User;
import com.knot.knot.exception.ResourceNotFoundException;
import com.knot.knot.mapper.EventMapper;
import com.knot.knot.repository.CollegeRepository;
import com.knot.knot.repository.EventRepository;
import com.knot.knot.repository.UserRepository;
import com.knot.knot.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {

    private static final org.slf4j.Logger logger =
            org.slf4j.LoggerFactory.getLogger(EventServiceImpl.class);

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private CollegeRepository collegeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public EventDto createEvent(EventDto dto) {

        Event event = EventMapper.toEntity(dto);

        College college = collegeRepository.findById(dto.getCollegeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("College not found"));

        User user = userRepository.findById(dto.getCreatedBy())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        event.setCollege(college);
        event.setCreatedBy(user);
        event.setAvailableSeats(dto.getCapacity());

        Event saved = eventRepository.save(event);

        logger.info("Event Created Successfully : {}", saved.getTitle());

        return EventMapper.toDto(saved);
    }

    @Override
    public List<EventDto> getAllEvents() {

        return eventRepository.findAll()
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    // ================= PAGINATION =================

    @Override
    public Page<EventDto> getAllEvents(int page,
                                       int size,
                                       String sortBy,
                                       String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Event> events = eventRepository.findAll(pageable);

        return events.map(EventMapper::toDto);
    }

    // ============================================

    @Override
    public EventDto getEventById(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        return EventMapper.toDto(event);
    }

    @Override
    public EventDto updateEvent(Long id, EventDto dto) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        College college = collegeRepository.findById(dto.getCollegeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("College not found"));

        User user = userRepository.findById(dto.getCreatedBy())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setCategory(dto.getCategory());
        event.setVenue(dto.getVenue());
        event.setEventDate(dto.getEventDate());
        event.setEventTime(dto.getEventTime());
        event.setCapacity(dto.getCapacity());
        event.setAvailableSeats(dto.getAvailableSeats());
        event.setRegistrationFee(dto.getRegistrationFee());
        event.setMode(dto.getMode());
        event.setOrganizer(dto.getOrganizer());
        event.setContactEmail(dto.getContactEmail());
        event.setRegistrationOpen(dto.getRegistrationOpen());
        event.setStatus(dto.getStatus());
        event.setPoster(dto.getPoster());

        event.setCollege(college);
        event.setCreatedBy(user);

        Event updated = eventRepository.save(event);

        logger.info("Event Updated : {}", updated.getTitle());

        return EventMapper.toDto(updated);
    }

    @Override
    public void deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));
        logger.warn("Deleting Event : {}", event.getTitle());
        eventRepository.delete(event);
    }

    @Override
    public List<EventDto> searchEvents(String title) {
        logger.info("Searching Event : {}", title);

        return eventRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getEventsByCategory(String category) {

        return eventRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getEventsByStatus(String status) {

        return eventRepository.findByStatusIgnoreCase(status)
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getEventsByCollege(Long collegeId) {

        return eventRepository.findByCollegeId(collegeId)
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getFreeEvents() {

        return eventRepository.findByRegistrationFee(0.0)
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getPaidEvents() {

        return eventRepository.findByRegistrationFeeGreaterThan(0.0)
                .stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }
}