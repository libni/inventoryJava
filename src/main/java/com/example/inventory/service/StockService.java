package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.example.inventory.model.StockMovement;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.StockMovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private NotificationService notificationService;

    @Transactional
    public StockMovement addStock(Long productId, Integer quantity, String reason, String reference) {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (!optionalProduct.isPresent()) {
            throw new RuntimeException("Product not found");
        }

        Product product = optionalProduct.get();
        int oldStock = product.getStockQuantity();
        product.setStockQuantity(oldStock + quantity);
        productRepository.save(product);

        StockMovement movement = new StockMovement(product, StockMovement.MovementType.INCOMING,
                quantity, reason, reference);
        StockMovement savedMovement = stockMovementRepository.save(movement);

        // Send notification
        notificationService.notifyStockMovement(product.getName(), quantity, "ENTRADA");

        return savedMovement;
    }

    @Transactional
    public StockMovement removeStock(Long productId, Integer quantity, String reason, String reference) {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (!optionalProduct.isPresent()) {
            throw new RuntimeException("Product not found");
        }

        Product product = optionalProduct.get();
        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock available");
        }

        int oldStock = product.getStockQuantity();
        product.setStockQuantity(oldStock - quantity);
        productRepository.save(product);

        StockMovement movement = new StockMovement(product, StockMovement.MovementType.OUTGOING,
                quantity, reason, reference);
        StockMovement savedMovement = stockMovementRepository.save(movement);

        // Send notification
        notificationService.notifyStockMovement(product.getName(), quantity, "SALIDA");

        // Check if stock is now low
        if (product.getStockQuantity() <= 10) {
            notificationService.sendImmediateAlert(
                String.format("Producto '%s' ahora tiene stock bajo: %d unidades",
                    product.getName(), product.getStockQuantity())
            );
        }

        return savedMovement;
    }

    public List<StockMovement> getStockMovementsForProduct(Long productId) {
        return stockMovementRepository.findByProductIdOrderByMovementDateDesc(productId);
    }

    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepository.findAll();
    }

    public List<StockMovement> getIncomingMovements() {
        return stockMovementRepository.findByMovementTypeOrderByMovementDateDesc(StockMovement.MovementType.INCOMING);
    }

    public List<StockMovement> getOutgoingMovements() {
        return stockMovementRepository.findByMovementTypeOrderByMovementDateDesc(StockMovement.MovementType.OUTGOING);
    }
}