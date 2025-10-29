package com.ticketsystem.tickets.application.usecase;

import com.ticketsystem.tickets.domain.model.Purchase;
import com.ticketsystem.tickets.domain.model.Ticket;
import com.ticketsystem.tickets.domain.port.out.PurchaseRepository;
import com.ticketsystem.tickets.domain.port.out.TicketRepository;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.PurchaseResponse;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.TicketResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ListUserPurchasesUseCase {

    private final PurchaseRepository purchaseRepository;
    private final TicketRepository ticketRepository;

    public List<PurchaseResponse> execute(Long userId) {
        List<Purchase> purchases = purchaseRepository.findByUserId(userId);

        return purchases.stream()
                .map(purchase -> {
                    List<Ticket> tickets = ticketRepository.findByPurchaseId(purchase.getId());
                    List<TicketResponse> ticketResponses = tickets.stream()
                            .map(this::toTicketResponse)
                            .collect(Collectors.toList());

                    return PurchaseResponse.builder()
                            .id(purchase.getId())
                            .purchaseCode(purchase.getPurchaseCode())
                            .userId(purchase.getUserId())
                            .eventId(purchase.getEventId())
                            .quantity(purchase.getQuantity())
                            .totalAmount(purchase.getTotalAmount())
                            .status(purchase.getStatus().name())
                            .createdAt(purchase.getCreatedAt())
                            .tickets(ticketResponses)
                            .build();
                })
                .collect(Collectors.toList());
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
