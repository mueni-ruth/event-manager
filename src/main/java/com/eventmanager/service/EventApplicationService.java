package com.eventmanager.service;

import com.eventmanager.dto.EventApplicationDto;
import com.eventmanager.enums.ApplicationStatus;

import java.util.List;

public interface EventApplicationService {
    EventApplicationDto applyForEvent(Long eventId);
    EventApplicationDto updateApplicationStatus(Long applicationId, ApplicationStatus status);
    List<EventApplicationDto> getUserApplications();
    List<EventApplicationDto> getEventApplications(Long eventId);
    EventApplicationDto getApplicationById(Long id);
}