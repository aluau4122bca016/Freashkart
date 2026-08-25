package com.example.freshkart.Service;

import com.example.freshkart.Model.User;
import com.example.freshkart.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    // Register User
    public User saveUser(User user) {
        return userRepo.save(user);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // Get User By Id
    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    // Login
    public User login(String email, String password) {

        User user = userRepo.findByEmailAndPassword(email, password);

        if(user == null){
            throw new RuntimeException("Invalid Email or Password");
        }

        return user;
    }

    // Update User
    public User updateUser(User user) {
        return userRepo.save(user);
    }

    // Delete User
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

}