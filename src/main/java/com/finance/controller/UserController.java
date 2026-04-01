package com.finance.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.entity.User;
import com.finance.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // ✅ CREATE USER
    @PostMapping
    public User create(@RequestBody User user) {
        return service.create(user);
    }

    // ✅ GET ALL USERS
    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    // ✅ UPDATE ROLE
    @PutMapping("/{id}/role")
    public User updateRole(@PathVariable Long id,
                           @RequestBody Map<String, String> request) {
        return service.updateRole(id, request.get("role"));
    }
}