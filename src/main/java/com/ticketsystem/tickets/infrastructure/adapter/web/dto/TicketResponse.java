package com.ticketsystem.tickets.infrastructure.adapter.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponse {
    
    private Long id;
    private Long eventId;
    private String ticketCode;
    private String attendeeName;
    private String attendeeCpf;
    private String attendeeEmail;
    private LocalDate attendeeBirthDate;
    private BigDecimal price;
    private String status;
}
