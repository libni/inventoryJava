package com.example.inventory.controller;

import com.example.inventory.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/low-stock")
    public List<String> getLowStockAlerts() {
        return notificationService.generateLowStockAlerts();
    }

    @GetMapping("/check")
    public String checkNotifications() {
        notificationService.checkLowStockAlerts();
        return "Verificación de notificaciones ejecutada. Revisa los logs para ver alertas.";
    }
}