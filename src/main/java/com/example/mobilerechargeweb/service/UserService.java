package com.example.mobilerechargeweb.service;

import com.example.mobilerechargeweb.model.User;
import com.example.mobilerechargeweb.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User addUser(User user) {
        return userRepo.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    public Optional<User> getUserByMobile(String mobileNumber) {
        return userRepo.findByMobileNumber(mobileNumber);
    }

    public User addMoney(Long userId, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        user.setWalletBalance(user.getWalletBalance() + amount);
        return userRepo.save(user);
    }

    public void deleteUser(Long id) {
        if (!userRepo.existsById(id)) throw new RuntimeException("User not found");
        userRepo.deleteById(id);
    }
}
