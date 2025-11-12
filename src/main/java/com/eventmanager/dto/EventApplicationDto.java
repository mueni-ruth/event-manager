package com.eventmanager.dto;

import com.eventmanager.enums.ApplicationStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventApplicationDto {
    private Long id;
    private Long eventId;
    private String eventTitle;
    private Long userId;
    private String userName;
    private LocalDateTime applicationDate;
    private ApplicationStatus status;
}