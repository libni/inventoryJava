package com.example.inventory.controller;

import com.example.inventory.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/total-value")
    public BigDecimal getTotalInventoryValue() {
        return reportService.getTotalInventoryValue();
    }

    @GetMapping("/summary")
    public Map<String, Object> getInventorySummary() {
        return reportService.getInventorySummary();
    }

    @GetMapping("/value-by-category")
    public Map<Long, BigDecimal> getValueByCategory() {
        return reportService.getValueByCategory();
    }
}