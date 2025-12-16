package com.example.salessystem.service;


import com.example.salessystem.logging.UpdateLogger;
import com.example.salessystem.model.*;
import com.example.salessystem.repository.ClientRepository;
import com.example.salessystem.repository.ProductRepository;
import com.example.salessystem.repository.SaleRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalesService {

    private final SaleRepository saleRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;
    private final UpdateLogger updateLogger;

    @Autowired
    public SalesService(SaleRepository saleRepository, ClientRepository clientRepository, ProductRepository productRepository, UpdateLogger updateLogger) {
        this.saleRepository = saleRepository;
        this.clientRepository = clientRepository;
        this.productRepository = productRepository;
        this.updateLogger = updateLogger;
    }

    // دالة جديدة: Find Sale by ID
    public Optional<Sale> findById(Long id) {
        return saleRepository.findById(id);
    }

    // 1- Fetch all sales operations
    public List<Sale> findAllSales() {
        return saleRepository.findAll();
    }

    // 2- Create new sales with multiple transactions
    @Transactional
    public Sale createNewSale(NewSaleRequest request) {
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new EntityNotFoundException("Client not found with ID: " + request.getClientId()));

        Sale newSale = new Sale();
        newSale.setClient(client);
        newSale.setSeller(request.getSeller());
        newSale.setTotal(0.0);

        double calculatedTotal = 0.0;
        for (SaleTransactionDTO transactionDTO : request.getTransactions()) {
            Product product = productRepository.findById(transactionDTO.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + transactionDTO.getProductId()));

            SaleTransaction transaction = new SaleTransaction();
            transaction.setSale(newSale);
            transaction.setProduct(product);
            transaction.setQuantity(transactionDTO.getQuantity());
            transaction.setPricePerUnit(transactionDTO.getPricePerUnit());

            calculatedTotal += transactionDTO.getQuantity() * transactionDTO.getPricePerUnit();

            newSale.getTransactions().add(transaction);
        }

        newSale.setTotal(calculatedTotal);
        Sale savedSale = saleRepository.save(newSale);

        updateLogger.logUpdate("SALE_CREATE", "Sale created with ID: " + savedSale.getId());

        return savedSale;
    }

    // 3- Edit quantities and prices of the sale
    @Transactional
    public Optional<Sale> updateSaleTransactions(Long saleId, List<SaleTransactionDTO> updatedTransactions) {
        Optional<Sale> saleOpt = saleRepository.findById(saleId);
        if (!saleOpt.isPresent()) {
            return Optional.empty();
        }

        Sale sale = saleOpt.get();

        sale.getTransactions().clear();
        double newTotal = 0.0;

        for (SaleTransactionDTO dto : updatedTransactions) {
            Product product = productRepository.findById(dto.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + dto.getProductId()));

            SaleTransaction transaction = new SaleTransaction();
            transaction.setSale(sale);
            transaction.setProduct(product);
            transaction.setQuantity(dto.getQuantity());
            transaction.setPricePerUnit(dto.getPricePerUnit());

            newTotal += dto.getQuantity() * dto.getPricePerUnit();
            sale.getTransactions().add(transaction);
        }

        sale.setTotal(newTotal);
        Sale updatedSale = saleRepository.save(sale);

        updateLogger.logUpdate("SALE_UPDATE", "Sale updated with ID: " + updatedSale.getId() + ". New Total: " + updatedSale.getTotal());

        return Optional.of(updatedSale);
    }
}