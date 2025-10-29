package com.ticketsystem.events.infrastructure.adapter.web.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CreateEventRequest {
    
    @NotBlank(message = "Nome do evento é obrigatório")
    private String name;
    
    @NotBlank(message = "Descrição é obrigatória")
    private String description;
    
    @NotNull(message = "Data do evento é obrigatória")
    @Future(message = "Data do evento deve ser futura")
    private LocalDateTime eventDate;
    
    @NotBlank(message = "Local é obrigatório")
    private String location;
    
    @NotNull(message = "Preço do ingresso é obrigatório")
    @DecimalMin(value = "0.0", message = "Preço deve ser maior ou igual a zero")
    private BigDecimal ticketPrice;
    
    @NotNull(message = "Quantidade de ingressos é obrigatória")
    @Min(value = 1, message = "Deve haver pelo menos 1 ingresso")
    private Integer totalTickets;
}
