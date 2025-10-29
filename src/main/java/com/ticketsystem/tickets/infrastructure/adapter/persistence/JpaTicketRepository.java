package com.ticketsystem.tickets.infrastructure.adapter.persistence;

import com.ticketsystem.tickets.domain.model.Ticket;
import com.ticketsystem.tickets.domain.port.out.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaTicketRepository implements TicketRepository {

    private final SpringDataTicketJpa jpa;

    @Override
    public Ticket save(Ticket ticket) {
        return jpa.save(ticket);
    }

    @Override
    public Optional<Ticket> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Ticket> findByTicketCode(String ticketCode) {
        return jpa.findByTicketCode(ticketCode);
    }

    @Override
    public List<Ticket> findByPurchaseId(Long purchaseId) {
        return jpa.findByPurchaseId(purchaseId);
    }

    @Override
    public List<Ticket> findByEventId(Long eventId) {
        return jpa.findByEventId(eventId);
    }

    @Override
    public long countByEventId(Long eventId) {
        return jpa.countByEventId(eventId);
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}
