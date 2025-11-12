package com.eventmanager.repository;

import com.eventmanager.entity.EventApplication;
import com.eventmanager.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventApplicationRepository extends JpaRepository<EventApplication, Long> {
    List<EventApplication> findByUserId(Long userId);
    List<EventApplication> findByEventId(Long eventId);
    List<EventApplication> findByStatus(ApplicationStatus status);
    boolean existsByEventIdAndUserId(Long eventId, Long userId);
    Optional<EventApplication> findByEventIdAndUserId(Long eventId, Long userId);
}