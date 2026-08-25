package com.example.freshkart.Repository;

import com.example.freshkart.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    // find products by category
    List<Product> findByCategory(String category);
}