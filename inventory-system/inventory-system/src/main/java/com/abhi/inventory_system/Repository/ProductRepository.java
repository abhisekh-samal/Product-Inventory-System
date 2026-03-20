package com.abhi.inventory_system.Repository;
import com.abhi.inventory_system.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Custom query: name not equal
    List<Product> findByNameNot(String name);
}