package com.example.salessystem.controller;

import com.example.salessystem.model.NewSaleRequest;
import com.example.salessystem.model.Sale;
import com.example.salessystem.model.SaleResponseDTO;
import com.example.salessystem.model.SaleTransaction;
import com.example.salessystem.model.SaleTransactionDTO;
import com.example.salessystem.service.SalesService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    private final SalesService salesService;

    @Autowired
    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    // 1- Fetch all sales operations (GET /api/sales)
    @GetMapping
    public ResponseEntity<List<SaleResponseDTO>> getAllSales() {
        List<Sale> sales = salesService.findAllSales();

        List<SaleResponseDTO> response = sales.stream()
                .map(this::mapSaleToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // 1.5 - Fetch single sale by ID (GET /api/sales/{id}/transactions)
    @GetMapping("/{id}/transactions")
    public ResponseEntity<?> getSingleSaleById(@PathVariable Long id) {

        return salesService.findById(id)
                .map(this::mapSaleToDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // 2- Create new sales with multiple transactions (POST /api/sales)
    @PostMapping
    public ResponseEntity<?> createSale(@RequestBody NewSaleRequest request) {
        try {
            Sale newSale = salesService.createNewSale(request);

            SaleResponseDTO responseDto = mapSaleToDto(newSale);

            return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
        } catch (EntityNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // 3- Edit quantities and prices of the sale (PUT /api/sales/{id}/transactions)
    @PutMapping("/{id}/transactions")
    public ResponseEntity<?> updateSale(@PathVariable Long id, @RequestBody List<SaleTransactionDTO> updatedTransactions) {
        try {
            return salesService.updateSaleTransactions(id, updatedTransactions)
                    .map(updatedSale -> ResponseEntity.ok(mapSaleToDto(updatedSale)))
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (EntityNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // ******
    // Mappers
    // ******

    private SaleResponseDTO mapSaleToDto(Sale sale) {
        SaleResponseDTO dto = new SaleResponseDTO();
        dto.setId(sale.getId());
        dto.setTotal(sale.getTotal());
        dto.setSeller(sale.getSeller());
        dto.setCreationDate(sale.getCreationDate());

        dto.setClientFullName(sale.getClient().getName() + " " + sale.getClient().getLastName());

        List<SaleTransactionDTO> transactionDtos = sale.getTransactions().stream()
                .map(this::mapTransactionToDto)
                .collect(Collectors.toList());

        dto.setTransactions(transactionDtos);

        return dto;
    }

    private SaleTransactionDTO mapTransactionToDto(SaleTransaction transaction) {
        SaleTransactionDTO dto = new SaleTransactionDTO();
        dto.setQuantity(transaction.getQuantity());
        dto.setPricePerUnit(transaction.getPricePerUnit());
        // dto.setProductId(transaction.getProduct().getId());
        return dto;
    }
}