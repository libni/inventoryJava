package com.example.inventory.controller;

import com.example.inventory.model.AuditLog;
import com.example.inventory.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    @Autowired
    private AuditService auditService;

    @GetMapping("/logs")
    public List<AuditLog> getAllAuditLogs() {
        return auditService.getAllAuditLogs();
    }

    @GetMapping("/logs/entity/{entityName}")
    public List<AuditLog> getAuditLogsForEntity(@PathVariable String entityName) {
        return auditService.getAuditLogsForEntity(entityName);
    }

    @GetMapping("/logs/entity/{entityName}/{entityId}")
    public List<AuditLog> getAuditLogsForEntityInstance(@PathVariable String entityName, @PathVariable String entityId) {
        return auditService.getAuditLogsForEntityInstance(entityName, entityId);
    }

    @GetMapping("/logs/user/{username}")
    public List<AuditLog> getAuditLogsForUser(@PathVariable String username) {
        return auditService.getAuditLogsForUser(username);
    }
}