package com.example.salessystem.service;



import com.example.salessystem.model.Product;
import com.example.salessystem.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1- Fetch products
    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    // 2- Create new product
    public Product createProduct(Product product) {
        // يتم تعيين creationDate تلقائياً في الكونستركتور
        return productRepository.save(product);
    }

    // 3- Update existing product
    public Optional<Product> updateProduct(Long id, Product updatedDetails) {
        return productRepository.findById(id).map(product -> {
            product.setName(updatedDetails.getName());
            product.setDescription(updatedDetails.getDescription());
            product.setCategory(updatedDetails.getCategory());
            return productRepository.save(product);
        });
    }
}