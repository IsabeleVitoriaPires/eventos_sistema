package com.ticketsystem.organizers.application.usecase;

import com.ticketsystem.events.domain.model.Event;
import com.ticketsystem.events.domain.port.out.EventRepository;
import com.ticketsystem.tickets.domain.port.out.PurchaseRepository;
import com.ticketsystem.tickets.domain.port.out.TicketRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GetDashboardMetricsUseCase {

    private final EventRepository eventRepository;
    private final TicketRepository ticketRepository;
    private final PurchaseRepository purchaseRepository;

    public DashboardMetricsResponse execute(Long organizerId) {
        List<Event> events = eventRepository.findByOrganizerId(organizerId);

        List<EventMetrics> eventMetrics = events.stream()
                .map(event -> {
                    long ticketsSold = ticketRepository.countByEventId(event.getId());
                    BigDecimal totalRevenue = purchaseRepository.sumTotalAmountByEventId(event.getId());

                    return EventMetrics.builder()
                            .eventId(event.getId())
                            .eventName(event.getName())
                            .totalTickets(event.getTotalTickets())
                            .ticketsSold((int) ticketsSold)
                            .availableTickets(event.getAvailableTickets())
                            .totalRevenue(totalRevenue != null ? totalRevenue : BigDecimal.ZERO)
                            .build();
                })
                .collect(Collectors.toList());

        int totalTicketsSold = eventMetrics.stream()
                .mapToInt(EventMetrics::getTicketsSold)
                .sum();

        BigDecimal totalRevenue = eventMetrics.stream()
                .map(EventMetrics::getTotalRevenue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return DashboardMetricsResponse.builder()
                .totalEvents(events.size())
                .totalTicketsSold(totalTicketsSold)
                .totalRevenue(totalRevenue)
                .events(eventMetrics)
                .build();
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class DashboardMetricsResponse {
        private Integer totalEvents;
        private Integer totalTicketsSold;
        private BigDecimal totalRevenue;
        private List<EventMetrics> events;
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class EventMetrics {
        private Long eventId;
        private String eventName;
        private Integer totalTickets;
        private Integer ticketsSold;
        private Integer availableTickets;
        private BigDecimal totalRevenue;
    }
}
