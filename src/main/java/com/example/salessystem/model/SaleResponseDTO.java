package com.example.salessystem.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO (Data Transfer Object) لتمثيل عملية البيع في الردود (GET).
 * تم تصميمه لتجنب مشاكل التكرار اللانهائي وعرض البيانات الزائدة.
 */
public class SaleResponseDTO {

    private Long id;
    private String clientFullName; // لعرض اسم العميل
    private String seller;
    private Double total;
    private LocalDateTime creationDate;

    // استخدام DTO آخر للعرض
    private List<SaleTransactionDTO> transactions;

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClientFullName() { return clientFullName; }
    public void setClientFullName(String clientFullName) { this.clientFullName = clientFullName; }

    public String getSeller() { return seller; }
    public void setSeller(String seller) { this.seller = seller; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }

    public List<SaleTransactionDTO> getTransactions() { return transactions; }
    public void setTransactions(List<SaleTransactionDTO> transactions) { this.transactions = transactions; }
}