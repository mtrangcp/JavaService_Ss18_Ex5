package com.btvn.ss18ex5.controller;

import com.btvn.ss18ex5.model.dto.response.RevenueReportResponse;
import com.btvn.ss18ex5.service.ReportService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/revenue")
    public ResponseEntity<List<RevenueReportResponse>> getRevenueReport(
            @RequestParam(value = "type", defaultValue = "month") String type) {
        return ResponseEntity.ok(reportService.getRevenueReport(type));
    }
}