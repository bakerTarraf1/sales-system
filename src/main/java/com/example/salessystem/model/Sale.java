package com.example.salessystem.model;

// تم إزالة: import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sales")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Column(nullable = false)
    private String seller;

    @Column(nullable = false)
    private Double total;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    // تم إزالة: @JsonManagedReference
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SaleTransaction> transactions = new ArrayList<>();

    // Constructors
    public Sale() {
        this.creationDate = LocalDateTime.now();
        this.total = 0.0;
    }

    // Getters and Setters (تم تركها كما هي)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public String getSeller() { return seller; }
    public void setSeller(String seller) { this.seller = seller; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }

    public List<SaleTransaction> getTransactions() { return transactions; }
    public void setTransactions(List<SaleTransaction> transactions) { this.transactions = transactions; }
}