package com.ticketsystem.tickets.application.usecase;

import com.ticketsystem.events.domain.model.Event;
import com.ticketsystem.events.domain.port.out.EventRepository;
import com.ticketsystem.tickets.domain.model.Purchase;
import com.ticketsystem.tickets.domain.model.Ticket;
import com.ticketsystem.tickets.domain.port.out.PurchaseRepository;
import com.ticketsystem.tickets.domain.port.out.TicketRepository;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.AttendeeRequest;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.PurchaseResponse;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.PurchaseTicketsRequest;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.TicketResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PurchaseTicketsUseCase {

    private final EventRepository eventRepository;
    private final PurchaseRepository purchaseRepository;
    private final TicketRepository ticketRepository;

    @Transactional
    public PurchaseResponse execute(PurchaseTicketsRequest request, Long userId) {
        // Validar evento existe
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Evento não encontrado"));

        int quantity = request.getAttendees().size();

        // Verificar disponibilidade
        if (!event.hasAvailableTickets(quantity)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, 
                    "Não há ingressos disponíveis suficientes");
        }

        // Criar compra
        BigDecimal totalAmount = event.getTicketPrice().multiply(BigDecimal.valueOf(quantity));
        Purchase purchase = Purchase.builder()
                .userId(userId)
                .eventId(event.getId())
                .quantity(quantity)
                .totalAmount(totalAmount)
                .status(Purchase.PurchaseStatus.CONFIRMED)
                .purchaseCode(generatePurchaseCode())
                .build();

        Purchase savedPurchase = purchaseRepository.save(purchase);

        // Criar ingressos
        List<Ticket> tickets = new ArrayList<>();
        for (AttendeeRequest attendee : request.getAttendees()) {
            Ticket ticket = Ticket.builder()
                    .eventId(event.getId())
                    .purchaseId(savedPurchase.getId())
                    .attendeeName(attendee.getFullName())
                    .attendeeCpf(attendee.getCpf())
                    .attendeeEmail(attendee.getEmail())
                    .attendeeBirthDate(attendee.getBirthDate())
                    .price(event.getTicketPrice())
                    .status(Ticket.TicketStatus.ACTIVE)
                    .ticketCode(generateTicketCode())
                    .build();
            
            tickets.add(ticketRepository.save(ticket));
        }

        // Reservar ingressos no evento
        event.reserveTickets(quantity);
        eventRepository.save(event);

        // Construir resposta
        List<TicketResponse> ticketResponses = tickets.stream()
                .map(this::toTicketResponse)
                .toList();

        return PurchaseResponse.builder()
                .id(savedPurchase.getId())
                .purchaseCode(savedPurchase.getPurchaseCode())
                .userId(savedPurchase.getUserId())
                .eventId(savedPurchase.getEventId())
                .quantity(savedPurchase.getQuantity())
                .totalAmount(savedPurchase.getTotalAmount())
                .status(savedPurchase.getStatus().name())
                .createdAt(savedPurchase.getCreatedAt())
                .tickets(ticketResponses)
                .build();
    }

    private String generatePurchaseCode() {
        return "PUR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateTicketCode() {
        return "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private TicketResponse toTicketResponse(Ticket ticket) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .eventId(ticket.getEventId())
                .ticketCode(ticket.getTicketCode())
                .attendeeName(ticket.getAttendeeName())
                .attendeeCpf(ticket.getAttendeeCpf())
                .attendeeEmail(ticket.getAttendeeEmail())
                .attendeeBirthDate(ticket.getAttendeeBirthDate())
                .price(ticket.getPrice())
                .status(ticket.getStatus().name())
                .build();
    }
}
