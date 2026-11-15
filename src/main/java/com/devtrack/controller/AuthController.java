
package com.devtrack.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devtrack.dto.request.AuthRequest;
import com.devtrack.dto.request.RegisterRequest;
import com.devtrack.dto.response.AuthResponse;
import com.devtrack.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@SecurityRequirements
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(
    name = "Authentication",
    description = "APIs for user registration and authentication"
)
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(
        summary = "Register a new user",
        description = "Creates a new user account using the provided registration details."
    )
    @SecurityRequirements
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "User registered successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid registration details"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "User already exists, if applicable"
        )
    })
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        AuthResponse response = authService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    @Operation(
        summary = "Authenticate user",
        description = "Validates user credentials and returns the authentication response, including the JWT when authentication succeeds."
    )
    @SecurityRequirements
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Authentication successful"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid login request"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Invalid credentials"
        )
    })
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody AuthRequest request) {

        AuthResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }
}
