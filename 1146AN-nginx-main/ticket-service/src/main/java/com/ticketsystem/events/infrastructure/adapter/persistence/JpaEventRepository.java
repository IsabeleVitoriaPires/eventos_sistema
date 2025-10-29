package com.ticketsystem.events.infrastructure.adapter.persistence;

import com.ticketsystem.events.domain.model.Event;
import com.ticketsystem.events.domain.port.out.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador JPA que implementa a porta EventRepository
 */
@Repository
@RequiredArgsConstructor
public class JpaEventRepository implements EventRepository {

    private final SpringDataEventJpa jpa;

    @Override
    public Event save(Event event) {
        return jpa.save(event);
    }

    @Override
    public Optional<Event> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<Event> findAll() {
        return jpa.findAll();
    }

    @Override
    public List<Event> findByNameContainingIgnoreCase(String name) {
        return jpa.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Event> findByOrganizerId(Long organizerId) {
        return jpa.findByOrganizerId(organizerId);
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }
}
