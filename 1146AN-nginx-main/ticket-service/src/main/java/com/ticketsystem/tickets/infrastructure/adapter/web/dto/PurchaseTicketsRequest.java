package com.ticketsystem.tickets.infrastructure.adapter.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
public class PurchaseTicketsRequest {
    
    @NotNull(message = "ID do evento é obrigatório")
    private Long eventId;
    
    @NotEmpty(message = "Deve haver pelo menos um participante")
    @Valid
    private List<AttendeeRequest> attendees;
}
