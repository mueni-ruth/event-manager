package com.eventmanager.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EventDto {
    private Long id;
    private String title;
    private String description;
    private LocalDate uploadDate;
    private LocalDate expiryDate;
    private Long organizerId;
    private String organizerName;
}