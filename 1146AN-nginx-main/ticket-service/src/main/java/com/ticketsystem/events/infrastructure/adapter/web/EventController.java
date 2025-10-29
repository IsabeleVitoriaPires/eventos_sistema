package com.ticketsystem.events.infrastructure.adapter.web;

import com.ticketsystem.events.application.usecase.CreateEventUseCase;
import com.ticketsystem.events.application.usecase.ListEventsUseCase;
import com.ticketsystem.events.infrastructure.adapter.web.dto.CreateEventRequest;
import com.ticketsystem.events.infrastructure.adapter.web.dto.EventResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final CreateEventUseCase createEventUseCase;
    private final ListEventsUseCase listEventsUseCase;

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody CreateEventRequest request,
            Authentication authentication) {
        
        Long organizerId = Long.valueOf(authentication.getName()); // User ID from JWT
        EventResponse response = createEventUseCase.execute(request, organizerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> listEvents() {
        List<EventResponse> events = listEventsUseCase.execute();
        return ResponseEntity.ok(events);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EventResponse>> searchEvents(
            @RequestParam String name) {
        List<EventResponse> events = listEventsUseCase.searchByName(name);
        return ResponseEntity.ok(events);
    }
}
