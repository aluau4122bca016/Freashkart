package com.example.freshkart.Repository;

import com.example.freshkart.Model.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface WishlistRepo extends JpaRepository<Wishlist, Long> {

}