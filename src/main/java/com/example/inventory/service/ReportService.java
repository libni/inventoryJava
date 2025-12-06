package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private ProductRepository productRepository;

    public BigDecimal getTotalInventoryValue() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(product -> product.getPrice().multiply(BigDecimal.valueOf(product.getStockQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, Object> getInventorySummary() {
        List<Product> products = productRepository.findAll();
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalProducts", products.size());
        summary.put("totalValue", getTotalInventoryValue());
        summary.put("lowStockProducts", productRepository.findByStockQuantityLessThan(10).size());
        return summary;
    }

    public Map<Long, BigDecimal> getValueByCategory() {
        List<Product> products = productRepository.findAll();
        Map<Long, BigDecimal> valueByCategory = new HashMap<>();
        for (Product product : products) {
            Long categoryId = product.getCategory() != null ? product.getCategory().getId() : 0L;
            BigDecimal value = product.getPrice().multiply(BigDecimal.valueOf(product.getStockQuantity()));
            valueByCategory.merge(categoryId, value, BigDecimal::add);
        }
        return valueByCategory;
    }
}