package com.example.freshkart.controller;

import com.example.freshkart.Model.Wishlist;
import com.example.freshkart.Service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wishlist")
@CrossOrigin(origins = "*")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    // Add Wishlist
    @PostMapping
    public Wishlist addWishlist(@RequestBody Wishlist wishlist) {
        return wishlistService.addWishlist(wishlist);
    }

    // Get All Wishlist
    @GetMapping
    public List<Wishlist> getAllWishlist() {
        return wishlistService.getAllWishlist();
    }

    // Get Wishlist By Id
    @GetMapping("/{id}")
    public Wishlist getWishlist(@PathVariable Long id) {
        return wishlistService.getWishlist(id).orElse(null);
    }

    // Update Wishlist
    @PutMapping("/{id}")
    public Wishlist updateWishlist(@PathVariable Long id,
                                   @RequestBody Wishlist wishlist) {

        wishlist.setId(id);

        return wishlistService.updateWishlist(wishlist);
    }

    // Delete Wishlist
    @DeleteMapping("/{id}")
    public String deleteWishlist(@PathVariable Long id) {

        wishlistService.deleteWishlist(id);

        return "Wishlist Item Deleted Successfully";
    }

    // Clear Wishlist
    @DeleteMapping("/clear")
    public String clearWishlist() {

        wishlistService.clearWishlist();

        return "Wishlist Cleared Successfully";
    }

}