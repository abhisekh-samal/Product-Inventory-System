package com.abhi.inventory_system.Service;

import com.abhi.inventory_system.Entity.Product;
import com.abhi.inventory_system.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Add product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // List all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Delete product
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    // Update quantity
    public Product updateQuantity(Long id, int quantity) {
        Product product = repository.findById(id).orElse(null);
        if (product != null) {
            product.setQuantity(quantity);
            return repository.save(product);
        }
        return null;
    }

    // Get products where name != given name
    public List<Product> getProductsNotMatchingName(String name) {
        return repository.findByNameNot(name);
    }
}