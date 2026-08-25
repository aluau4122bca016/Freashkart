package com.example.freshkart.Service;

import com.example.freshkart.Model.Wishlist;
import com.example.freshkart.Repository.WishlistRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepo wishlistRepo;

    // Add Wishlist
    public Wishlist addWishlist(Wishlist wishlist) {
        return wishlistRepo.save(wishlist);
    }

    // Get All Wishlist
    public List<Wishlist> getAllWishlist() {
        return wishlistRepo.findAll();
    }

    // Get Wishlist By Id
    public Optional<Wishlist> getWishlist(Long id) {
        return wishlistRepo.findById(id);
    }

    // Update Wishlist
    public Wishlist updateWishlist(Wishlist wishlist) {
        return wishlistRepo.save(wishlist);
    }

    // Delete Wishlist
    public void deleteWishlist(Long id) {
        wishlistRepo.deleteById(id);
    }

    // Clear Wishlist
    public void clearWishlist() {
        wishlistRepo.deleteAll();
    }

    // Total Wishlist Items (for Admin Dashboard)
    public long getWishlistCount() {
        return wishlistRepo.count();
    }

}