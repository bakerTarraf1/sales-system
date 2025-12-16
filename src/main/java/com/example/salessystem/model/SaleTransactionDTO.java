package com.example.salessystem.model;


// DTO - Data Transfer Object لإنشاء صفقة جديدة
public class SaleTransactionDTO {
    private Long productId;
    private Integer quantity;
    private Double pricePerUnit;

    // Constructors (Non-Lombok)
    public SaleTransactionDTO() {}

    // Getters and Setters (Non-Lombok)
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

    public Double getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(Double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }
}