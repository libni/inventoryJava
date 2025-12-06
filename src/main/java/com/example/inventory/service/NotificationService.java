package com.example.inventory.service;

import com.example.inventory.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @Autowired
    private ProductService productService;

    // Check for low stock every 5 minutes (300000 ms)
    @Scheduled(fixedRate = 300000)
    public void checkLowStockAlerts() {
        List<Product> lowStockProducts = productService.getLowStockProducts(10);

        if (!lowStockProducts.isEmpty()) {
            logger.warn("ALERTA: {} productos con stock bajo detectados", lowStockProducts.size());

            for (Product product : lowStockProducts) {
                String alertMessage = String.format(
                    "Producto '%s' (ID: %d) tiene stock bajo: %d unidades restantes",
                    product.getName(), product.getId(), product.getStockQuantity()
                );
                logger.warn("LOW STOCK ALERT: {}", alertMessage);

                // Here you could send email notifications, SMS, etc.
                // For example:
                // emailService.sendAlert("admin@inventory.com", "Alerta de Stock Bajo", alertMessage);
            }
        }
    }

    public List<String> generateLowStockAlerts() {
        List<Product> lowStockProducts = productService.getLowStockProducts(10);

        return lowStockProducts.stream()
            .map(product -> String.format(
                "Producto '%s' tiene solo %d unidades en stock (ID: %d)",
                product.getName(), product.getStockQuantity(), product.getId()
            ))
            .toList();
    }

    public void sendImmediateAlert(String message) {
        logger.error("IMMEDIATE ALERT: {}", message);
        // Could be extended to send immediate notifications
    }

    public void notifyStockMovement(String productName, int quantity, String type) {
        String message = String.format("Movimiento de stock: %s - %d unidades (%s)",
            productName, quantity, type);
        logger.info("STOCK MOVEMENT: {}", message);
    }
}