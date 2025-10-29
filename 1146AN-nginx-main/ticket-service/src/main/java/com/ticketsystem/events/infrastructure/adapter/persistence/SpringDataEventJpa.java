package com.ticketsystem.events.infrastructure.adapter.persistence;

import com.ticketsystem.events.domain.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Interface Spring Data JPA para Event
 */
public interface SpringDataEventJpa extends JpaRepository<Event, Long> {
    
    List<Event> findByNameContainingIgnoreCase(String name);
    
    List<Event> findByOrganizerId(Long organizerId);
}
