package com.ticketsystem.events.application.usecase;

import com.ticketsystem.events.domain.model.Event;
import com.ticketsystem.events.domain.port.out.EventRepository;
import com.ticketsystem.events.infrastructure.adapter.web.dto.CreateEventRequest;
import com.ticketsystem.events.infrastructure.adapter.web.dto.EventResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateEventUseCase {

    private final EventRepository eventRepository;

    @Transactional
    public EventResponse execute(CreateEventRequest request, Long organizerId) {
        Event event = Event.builder()
                .name(request.getName())
                .description(request.getDescription())
                .eventDate(request.getEventDate())
                .location(request.getLocation())
                .ticketPrice(request.getTicketPrice())
                .totalTickets(request.getTotalTickets())
                .availableTickets(request.getTotalTickets())
                .organizerId(organizerId)
                .build();

        Event savedEvent = eventRepository.save(event);

        return EventResponse.builder()
                .id(savedEvent.getId())
                .name(savedEvent.getName())
                .description(savedEvent.getDescription())
                .eventDate(savedEvent.getEventDate())
                .location(savedEvent.getLocation())
                .ticketPrice(savedEvent.getTicketPrice())
                .totalTickets(savedEvent.getTotalTickets())
                .availableTickets(savedEvent.getAvailableTickets())
                .organizerId(savedEvent.getOrganizerId())
                .createdAt(savedEvent.getCreatedAt())
                .build();
    }
}
