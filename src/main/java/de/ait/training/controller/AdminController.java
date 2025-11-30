package de.ait.training.controller;

import de.ait.training.model.User;
import de.ait.training.repository.HotelUserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdminController {
    private final HotelUserRepository userRepository;

    public AdminController(HotelUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/api/admin/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}