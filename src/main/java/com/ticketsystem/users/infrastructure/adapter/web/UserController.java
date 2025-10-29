package com.ticketsystem.users.infrastructure.adapter.web;

import com.ticketsystem.users.application.usecase.LoginUserUseCase;
import com.ticketsystem.users.application.usecase.RegisterUserUseCase;
import com.ticketsystem.users.infrastructure.adapter.web.dto.AuthResponse;
import com.ticketsystem.users.infrastructure.adapter.web.dto.LoginRequest;
import com.ticketsystem.users.infrastructure.adapter.web.dto.RegisterRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;

    @PostMapping("/users/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = registerUserUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = loginUserUseCase.execute(request);
        return ResponseEntity.ok(response);
    }
}
