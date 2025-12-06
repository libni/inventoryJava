package com.example.inventory.dto;

public class StockOperationDto {

    private Long productId;
    private Integer quantity;
    private String reason;
    private String reference;

    // Constructors
    public StockOperationDto() {}

    public StockOperationDto(Long productId, Integer quantity, String reason, String reference) {
        this.productId = productId;
        this.quantity = quantity;
        this.reason = reason;
        this.reference = reference;
    }

    // Getters and Setters
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}