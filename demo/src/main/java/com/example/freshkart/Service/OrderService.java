package com.example.freshkart.Service;

import com.example.freshkart.Model.Order;
import com.example.freshkart.Repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    // Save Order
    public Order saveOrder(Order order) {
        return orderRepo.save(order);
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // Get Order By Id
    public Optional<Order> getOrderById(Long id) {
        return orderRepo.findById(id);
    }

    // Update Order
    public Order updateOrder(Order order) {

        Optional<Order> existing = orderRepo.findById(order.getId());

        if (existing.isPresent()) {

            Order old = existing.get();

            old.setCustomerName(order.getCustomerName());
            old.setProductName(order.getProductName());
            old.setQuantity(order.getQuantity());
            old.setPrice(order.getPrice());
            old.setTotal(order.getTotal());
            old.setAddress(order.getAddress());
            old.setStatus(order.getStatus());

            return orderRepo.save(old);
        }

        return null;
    }

    // Delete Order
    public void deleteOrder(Long id) {
        orderRepo.deleteById(id);
    }

    // Delete All Orders
    public void clearOrders() {
        orderRepo.deleteAll();
    }

    // Total Orders
    public long getTotalOrders() {
        return orderRepo.count();
    }

    // Total Revenue
    public double getTotalRevenue() {

        List<Order> orders = orderRepo.findAll();

        double revenue = 0;

        for (Order order : orders) {
            revenue += order.getTotal();
        }

        return revenue;
    }

}