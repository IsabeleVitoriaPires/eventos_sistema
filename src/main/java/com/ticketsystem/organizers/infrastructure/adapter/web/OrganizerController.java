package com.ticketsystem.organizers.infrastructure.adapter.web;

import com.ticketsystem.organizers.application.usecase.GetDashboardMetricsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class OrganizerController {

    private final GetDashboardMetricsUseCase getDashboardMetricsUseCase;

    @GetMapping
    public ResponseEntity<GetDashboardMetricsUseCase.DashboardMetricsResponse> getDashboard(
            Authentication authentication) {
        
        Long organizerId = Long.valueOf(authentication.getName());
        GetDashboardMetricsUseCase.DashboardMetricsResponse metrics = 
                getDashboardMetricsUseCase.execute(organizerId);
        return ResponseEntity.ok(metrics);
    }
}
