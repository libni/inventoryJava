package com.example.inventory.service;

import com.example.inventory.model.AuditLog;
import com.example.inventory.repository.AuditLogRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private ObjectMapper objectMapper;

    public void logCreate(String entityName, Object entity, String entityId) {
        try {
            String newValue = objectMapper.writeValueAsString(entity);
            AuditLog auditLog = new AuditLog(
                entityName,
                entityId,
                "CREATE",
                null,
                newValue,
                getCurrentUsername(),
                getCurrentIpAddress()
            );
            auditLogRepository.save(auditLog);
        } catch (JsonProcessingException e) {
            // Log error but don't fail the operation
            System.err.println("Error serializing entity for audit log: " + e.getMessage());
        }
    }

    public void logUpdate(String entityName, Object oldEntity, Object newEntity, String entityId) {
        try {
            String oldValue = objectMapper.writeValueAsString(oldEntity);
            String newValue = objectMapper.writeValueAsString(newEntity);
            AuditLog auditLog = new AuditLog(
                entityName,
                entityId,
                "UPDATE",
                oldValue,
                newValue,
                getCurrentUsername(),
                getCurrentIpAddress()
            );
            auditLogRepository.save(auditLog);
        } catch (JsonProcessingException e) {
            System.err.println("Error serializing entities for audit log: " + e.getMessage());
        }
    }

    public void logDelete(String entityName, Object entity, String entityId) {
        try {
            String oldValue = objectMapper.writeValueAsString(entity);
            AuditLog auditLog = new AuditLog(
                entityName,
                entityId,
                "DELETE",
                oldValue,
                null,
                getCurrentUsername(),
                getCurrentIpAddress()
            );
            auditLogRepository.save(auditLog);
        } catch (JsonProcessingException e) {
            System.err.println("Error serializing entity for audit log: " + e.getMessage());
        }
    }

    public List<AuditLog> getAuditLogsForEntity(String entityName) {
        return auditLogRepository.findByEntityNameOrderByTimestampDesc(entityName);
    }

    public List<AuditLog> getAuditLogsForUser(String username) {
        return auditLogRepository.findByUsernameOrderByTimestampDesc(username);
    }

    public List<AuditLog> getAuditLogsForEntityInstance(String entityName, String entityId) {
        return auditLogRepository.findByEntityNameAndEntityIdOrderByTimestampDesc(entityName, entityId);
    }

    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAll();
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof org.springframework.security.core.userdetails.User) {
            return ((org.springframework.security.core.userdetails.User) authentication.getPrincipal()).getUsername();
        }
        return "system";
    }

    private String getCurrentIpAddress() {
        // This would need HttpServletRequest to get the actual IP
        // For now, return a placeholder
        return "unknown";
    }
}