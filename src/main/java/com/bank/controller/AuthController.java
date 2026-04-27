package com.bank.controller;

import com.bank.model.User;
import com.bank.service.AuthService;
import com.bank.dto.LoginRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired

    private AuthService authService;

    // ================================
    // Register User
    // ================================
    @PostMapping("/register")

    public User registerUser(@RequestBody User user) {

        return authService.registerUser(user);

    }

    // ================================
    // Login User
    // ================================
    @PostMapping("/login")

    public User loginUser(@RequestBody LoginRequest request) {

        return authService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return authService.getAllUsers();
    }


    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {

        return authService.getUserById(id);

    }


    // ================================
// Update User  
// ================================
    @PutMapping("/update/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return authService.updateUser(id, user);
    }

    // ================================
// Delete User
// ================================
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        authService.deleteUser(id);

        return "User deleted successfully";
    }


}
