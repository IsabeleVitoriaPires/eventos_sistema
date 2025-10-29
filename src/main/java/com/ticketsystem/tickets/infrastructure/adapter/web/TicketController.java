package com.ticketsystem.tickets.infrastructure.adapter.web;

import com.ticketsystem.tickets.application.usecase.ListUserPurchasesUseCase;
import com.ticketsystem.tickets.application.usecase.PurchaseTicketsUseCase;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.PurchaseResponse;
import com.ticketsystem.tickets.infrastructure.adapter.web.dto.PurchaseTicketsRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final PurchaseTicketsUseCase purchaseTicketsUseCase;
    private final ListUserPurchasesUseCase listUserPurchasesUseCase;

    @PostMapping("/purchase")
    public ResponseEntity<PurchaseResponse> purchaseTickets(
            @Valid @RequestBody PurchaseTicketsRequest request,
            Authentication authentication) {
        
        Long userId = Long.valueOf(authentication.getName());
        PurchaseResponse response = purchaseTicketsUseCase.execute(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/my-purchases")
    public ResponseEntity<List<PurchaseResponse>> getMyPurchases(
            Authentication authentication) {
        
        Long userId = Long.valueOf(authentication.getName());
        List<PurchaseResponse> purchases = listUserPurchasesUseCase.execute(userId);
        return ResponseEntity.ok(purchases);
    }
}
