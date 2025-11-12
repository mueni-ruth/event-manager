package com.eventmanager.repository;

import com.eventmanager.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByOrganizerId(Long organizerId);
    
    @Query("SELECT e FROM Event e WHERE e.expiryDate >= :currentDate ORDER BY e.uploadDate DESC")
    List<Event> findActiveEvents(LocalDate currentDate);
    
    List<Event> findByTitleContainingIgnoreCase(String title);
}