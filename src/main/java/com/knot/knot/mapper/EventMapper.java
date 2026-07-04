package com.knot.knot.mapper;

import com.knot.knot.dto.EventDto;
import com.knot.knot.entity.Event;

public class EventMapper {

    public static Event toEntity(EventDto dto) {

        Event event = new Event();

        event.setId(dto.getId());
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

        return event;
    }

    public static EventDto toDto(Event event) {

        EventDto dto = new EventDto();

        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setCategory(event.getCategory());
        dto.setVenue(event.getVenue());
        dto.setEventDate(event.getEventDate());
        dto.setEventTime(event.getEventTime());
        dto.setCapacity(event.getCapacity());
        dto.setAvailableSeats(event.getAvailableSeats());
        dto.setRegistrationFee(event.getRegistrationFee());
        dto.setMode(event.getMode());
        dto.setOrganizer(event.getOrganizer());
        dto.setContactEmail(event.getContactEmail());
        dto.setRegistrationOpen(event.getRegistrationOpen());
        dto.setStatus(event.getStatus());
        dto.setPoster(event.getPoster());

        if (event.getCollege() != null) {
            dto.setCollegeId(event.getCollege().getId());
        }

        if (event.getCreatedBy() != null) {
            dto.setCreatedBy(event.getCreatedBy().getId());
        }

        return dto;
    }
}