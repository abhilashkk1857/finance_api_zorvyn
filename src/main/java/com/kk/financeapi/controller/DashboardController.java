package com.kk.financeapi.controller;

import com.kk.financeapi.dto.CategoryResponse;
import com.kk.financeapi.dto.DashboardResponse;
import com.kk.financeapi.dto.TrendResponse;
import com.kk.financeapi.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public ResponseEntity<DashboardResponse> getSummary() {
        DashboardResponse summary = dashboardService.getSummary();
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/trends")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_ANALYST')")
    public ResponseEntity<List<TrendResponse>> getTrends() {
        List<TrendResponse> trends = dashboardService.getTrends();
        return ResponseEntity.ok(trends);
    }

    @GetMapping("/categories")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_ANALYST')")
    public ResponseEntity<List<CategoryResponse>> getCategories() {
        List<CategoryResponse> categories = dashboardService.getCategories();
        return ResponseEntity.ok(categories);
    }
}
