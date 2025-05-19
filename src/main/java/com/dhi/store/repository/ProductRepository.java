package com.dhi.store.repository;

import com.dhi.store.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Custom query methods can be defined here if needed
    // For example, findByCategory, findByPriceRange, etc.
}
