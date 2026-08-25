package com.example.freshkart.controller;

import com.example.freshkart.Model.Cart;
import com.example.freshkart.Service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add To Cart
    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    // Get All Cart Items (Admin)
    @GetMapping
    public List<Cart> getAllCartItems() {
        return cartService.getAllCartItems();
    }

    // Get Cart By User Email
    @GetMapping("/{email}")
    public List<Cart> getCart(@PathVariable String email) {
        return cartService.getCartByUser(email);
    }

    // Delete Cart Item
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        cartService.deleteItem(id);
        return "Item Deleted Successfully";
    }

    // Clear User Cart
    @DeleteMapping("/clear/{email}")
    public String clearCart(@PathVariable String email) {
        cartService.clearCart(email);
        return "Cart Cleared Successfully";
    }

    // Increase Quantity
    @PutMapping("/inc/{id}")
    public void increaseQty(@PathVariable Long id) {
        cartService.increaseQty(id);
    }

    // Decrease Quantity
    @PutMapping("/dec/{id}")
    public void decreaseQty(@PathVariable Long id) {
        cartService.decreaseQty(id);
    }

}