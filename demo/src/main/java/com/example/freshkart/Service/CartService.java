package com.example.freshkart.Service;

import com.example.freshkart.Model.Cart;
import com.example.freshkart.Repository.CartRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepo cartRepo;

    public CartService(CartRepo cartRepo) {
        this.cartRepo = cartRepo;
    }

    // Add To Cart
    public Cart addToCart(Cart cart) {

        Cart existing = cartRepo.findByUserEmail(cart.getUserEmail())
                .stream()
                .filter(c -> c.getProductName().equals(cart.getProductName()))
                .findFirst()
                .orElse(null);

        if (existing != null) {

            existing.setQuantity(existing.getQuantity() + 1);

            return cartRepo.save(existing);
        }

        if (cart.getQuantity() == 0) {
            cart.setQuantity(1);
        }

        return cartRepo.save(cart);
    }

    // Get All Cart Items
    public List<Cart> getAllCartItems() {
        return cartRepo.findAll();
    }

    // Get Cart By User
    public List<Cart> getCartByUser(String email) {
        return cartRepo.findByUserEmail(email);
    }

    // Delete Item
    public void deleteItem(Long id) {
        cartRepo.deleteById(id);
    }

    // Clear Cart
    public void clearCart(String email) {
        cartRepo.deleteAll(cartRepo.findByUserEmail(email));
    }

    // Increase Quantity
    public void increaseQty(Long id) {

        Cart cart = cartRepo.findById(id).orElseThrow();

        cart.setQuantity(cart.getQuantity() + 1);

        cartRepo.save(cart);
    }

    // Decrease Quantity
    public void decreaseQty(Long id) {

        Cart cart = cartRepo.findById(id).orElseThrow();

        if (cart.getQuantity() > 1) {

            cart.setQuantity(cart.getQuantity() - 1);

            cartRepo.save(cart);

        } else {

            cartRepo.deleteById(id);

        }
    }

}