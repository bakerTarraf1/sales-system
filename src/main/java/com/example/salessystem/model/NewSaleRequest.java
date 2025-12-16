package com.example.salessystem.model;


import java.util.List;

// DTO - Data Transfer Object لإنشاء عملية بيع جديدة كاملة
public class NewSaleRequest {
    private Long clientId;
    private String seller;
    private List<SaleTransactionDTO> transactions;

    // Constructors (Non-Lombok)
    public NewSaleRequest() {}

    // Getters and Setters (Non-Lombok)
    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public List<SaleTransactionDTO> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<SaleTransactionDTO> transactions) {
        this.transactions = transactions;
    }
}
