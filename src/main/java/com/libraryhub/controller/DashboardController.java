package com.libraryhub.controller;

import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/dashboard") @RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;
    @GetMapping public ResponseEntity<ApiResponse.DashboardStats> getStats() { return ResponseEntity.ok(dashboardService.getStats()); }
}
