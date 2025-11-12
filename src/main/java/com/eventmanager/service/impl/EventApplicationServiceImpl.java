package com.eventmanager.service.impl;

import com.eventmanager.dto.EventApplicationDto;
import com.eventmanager.entity.Event;
import com.eventmanager.entity.EventApplication;
import com.eventmanager.entity.User;
import com.eventmanager.enums.ApplicationStatus;
import com.eventmanager.repository.EventApplicationRepository;
import com.eventmanager.repository.EventRepository;
import com.eventmanager.repository.UserRepository;
import com.eventmanager.service.EventApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventApplicationServiceImpl implements EventApplicationService {

    private final EventApplicationRepository eventApplicationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Override
    public EventApplicationDto applyForEvent(Long eventId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        // Check if user already applied
        boolean alreadyApplied = eventApplicationRepository.existsByEventIdAndUserId(eventId, user.getId());
        if (alreadyApplied) {
            throw new RuntimeException("You have already applied for this event");
        }

        EventApplication application = EventApplication.builder()
                .event(event)
                .user(user)
                .applicationDate(LocalDateTime.now())
                .status(ApplicationStatus.PENDING)
                .build();

        EventApplication savedApplication = eventApplicationRepository.save(application);
        return convertToDto(savedApplication);
    }

    @Override
    public EventApplicationDto updateApplicationStatus(Long applicationId, ApplicationStatus status) {
        EventApplication application = eventApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setStatus(status);
        EventApplication updatedApplication = eventApplicationRepository.save(application);
        return convertToDto(updatedApplication);
    }

    @Override
    public List<EventApplicationDto> getUserApplications() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return eventApplicationRepository.findByUserId(user.getId()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventApplicationDto> getEventApplications(Long eventId) {
        return eventApplicationRepository.findByEventId(eventId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public EventApplicationDto getApplicationById(Long id) {
        EventApplication application = eventApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        return convertToDto(application);
    }

    private EventApplicationDto convertToDto(EventApplication application) {
        EventApplicationDto dto = new EventApplicationDto();
        dto.setId(application.getId());
        dto.setEventId(application.getEvent().getId());
        dto.setEventTitle(application.getEvent().getTitle());
        dto.setUserId(application.getUser().getId());
        dto.setUserName(application.getUser().getUsername());
        dto.setApplicationDate(application.getApplicationDate());
        dto.setStatus(application.getStatus());
        return dto;
    }
}