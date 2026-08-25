package com.example.freshkart.Repository;

import com.example.freshkart.Model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepo extends JpaRepository<Cart, Long> {

    List<Cart> findByUserEmail(String userEmail);
}