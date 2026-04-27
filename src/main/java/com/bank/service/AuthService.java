package com.bank.service;

import com.bank.model.User;
import com.bank.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // ================================
    // Register User
    // ================================
    public User registerUser(User user) {

        // Check if email already exists
        if (userRepository
                .findByEmail(user.getEmail())
                .isPresent()) {

            throw new RuntimeException(
                    "Email already registered"
            );
        }


        // Set default role
        user.setRole("USER");

        // Set created date
        user.setCreatedAt(
                LocalDateTime.now()
        );

        return userRepository.save(user);
    }

    // ================================
    // Login User
    // ================================
    public User loginUser(String email,
                          String password) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));
        // Check password
        if (!user.getPassword()
                .equals(password)) {

            throw new RuntimeException(
                    "Invalid password"
            );
        }

        return user;
    }


    // View all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

    }

    // ================================
// Update User
// ================================
    public User updateUser(Long id, User updatedUser) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + id
                        ));

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(updatedUser.getPassword());

        return userRepository.save(user);
    }

    // ================================
// Delete User
// ================================
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + id
                        ));

        userRepository.delete(user);
    }

}
