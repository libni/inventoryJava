package com.example.inventory.controller;

import com.example.inventory.dto.StockOperationDto;
import com.example.inventory.model.StockMovement;
import com.example.inventory.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @Autowired
    private StockService stockService;

    @PostMapping("/add")
    public ResponseEntity<StockMovement> addStock(@RequestBody StockOperationDto stockOperation) {
        try {
            StockMovement movement = stockService.addStock(
                stockOperation.getProductId(),
                stockOperation.getQuantity(),
                stockOperation.getReason(),
                stockOperation.getReference()
            );
            return ResponseEntity.ok(movement);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/remove")
    public ResponseEntity<StockMovement> removeStock(@RequestBody StockOperationDto stockOperation) {
        try {
            StockMovement movement = stockService.removeStock(
                stockOperation.getProductId(),
                stockOperation.getQuantity(),
                stockOperation.getReason(),
                stockOperation.getReference()
            );
            return ResponseEntity.ok(movement);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/movements")
    public List<StockMovement> getAllStockMovements() {
        return stockService.getAllStockMovements();
    }

    @GetMapping("/movements/product/{productId}")
    public List<StockMovement> getStockMovementsForProduct(@PathVariable Long productId) {
        return stockService.getStockMovementsForProduct(productId);
    }

    @GetMapping("/movements/incoming")
    public List<StockMovement> getIncomingMovements() {
        return stockService.getIncomingMovements();
    }

    @GetMapping("/movements/outgoing")
    public List<StockMovement> getOutgoingMovements() {
        return stockService.getOutgoingMovements();
    }
}