package com.abhi.inventory_system.Controller;
import com.abhi.inventory_system.Entity.Product;
import com.abhi.inventory_system.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Add product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // Get all
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Deleted successfully";
    }

    // Update quantity
    @PutMapping("/{id}")
    public Product updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return service.updateQuantity(id, quantity);
    }

    // Condition: name != something
    @GetMapping("/not")
    public List<Product> getProductsNotMatching(@RequestParam String name) {
        return service.getProductsNotMatchingName(name);
    }
}