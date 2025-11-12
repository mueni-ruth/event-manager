package com.eventmanager.service;

import com.eventmanager.dto.EventDto;
import com.eventmanager.entity.Event;

import java.util.List;

public interface EventService {
    EventDto createEvent(Event event);
    List<EventDto> getAllEvents();
    EventDto getEventById(Long id);
    EventDto updateEvent(Long id, Event eventDetails);
    void deleteEvent(Long id);
    List<EventDto> getActiveEvents();
    List<EventDto> getEventsByOrganizer(Long organizerId);
}