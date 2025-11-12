package com.eventmanager.service.impl;

import com.eventmanager.dto.EventDto;
import com.eventmanager.entity.Event;
import com.eventmanager.entity.User;
import com.eventmanager.repository.EventRepository;
import com.eventmanager.repository.UserRepository;
import com.eventmanager.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    
    @Override
    public EventDto createEvent(Event event) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User organizer = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        event.setOrganizer(organizer);
        event.setUploadDate(LocalDate.now());
        
        Event savedEvent = eventRepository.save(event);
        return convertToDto(savedEvent);
    }
    
    @Override
    public List<EventDto> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public EventDto getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return convertToDto(event);
    }
    
    @Override
    public EventDto updateEvent(Long id, Event eventDetails) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        
        event.setTitle(eventDetails.getTitle());
        event.setDescription(eventDetails.getDescription());
        event.setExpiryDate(eventDetails.getExpiryDate());
        
        Event updatedEvent = eventRepository.save(event);
        return convertToDto(updatedEvent);
    }
    
    @Override
    public void deleteEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        eventRepository.delete(event);
    }
    
    @Override
    public List<EventDto> getActiveEvents() {
        return eventRepository.findActiveEvents(LocalDate.now()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<EventDto> getEventsByOrganizer(Long organizerId) {
        return eventRepository.findByOrganizerId(organizerId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    private EventDto convertToDto(Event event) {
        EventDto dto = new EventDto();
        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setUploadDate(event.getUploadDate());
        dto.setExpiryDate(event.getExpiryDate());
        dto.setOrganizerId(event.getOrganizer().getId());
        dto.setOrganizerName(event.getOrganizer().getUsername());
        return dto;
    }
}