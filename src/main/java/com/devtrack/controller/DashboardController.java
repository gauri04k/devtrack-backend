
package com.devtrack.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devtrack.dto.response.DashboardResponse;
import com.devtrack.service.DashboardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users/{userId}/dashboard")
@Tag(
    name = "Dashboard",
    description = "APIs for retrieving user dashboard statistics and activity"
)
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    @Operation(
        summary = "Get user dashboard",
        description = "Retrieves dashboard information for the specified user, including available dashboard statistics and activity."
    )
    public ResponseEntity<DashboardResponse> getDashboard(
            @PathVariable Long userId) {

        DashboardResponse response =
                dashboardService.getDashboard(userId);

        return ResponseEntity.ok(response);
    }
}
