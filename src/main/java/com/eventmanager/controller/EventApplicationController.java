package com.eventmanager.controller;

import com.eventmanager.dto.EventApplicationDto;
import com.eventmanager.enums.ApplicationStatus;
import com.eventmanager.service.EventApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class EventApplicationController {

    private final EventApplicationService eventApplicationService;

    @PostMapping("/events/{eventId}/apply")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<EventApplicationDto> applyForEvent(@PathVariable Long eventId) {
        EventApplicationDto application = eventApplicationService.applyForEvent(eventId);
        return ResponseEntity.ok(application);
    }

    @PutMapping("/{applicationId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventApplicationDto> updateApplicationStatus(
            @PathVariable Long applicationId,
            @RequestParam ApplicationStatus status) {
        EventApplicationDto updatedApplication = eventApplicationService.updateApplicationStatus(applicationId, status);
        return ResponseEntity.ok(updatedApplication);
    }

    @GetMapping("/my-applications")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<EventApplicationDto>> getUserApplications() {
        List<EventApplicationDto> applications = eventApplicationService.getUserApplications();
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/event/{eventId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EventApplicationDto>> getEventApplications(@PathVariable Long eventId) {
        List<EventApplicationDto> applications = eventApplicationService.getEventApplications(eventId);
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<EventApplicationDto> getApplicationById(@PathVariable Long id) {
        EventApplicationDto application = eventApplicationService.getApplicationById(id);
        return ResponseEntity.ok(application);
    }
}