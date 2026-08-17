package com.assetmanagement.asset_management.controller;

import com.assetmanagement.asset_management.dto.UserResponseDTO;
import com.assetmanagement.asset_management.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

   @GetMapping("/{id}")
public ResponseEntity<UserResponseDTO> getUserById(
        @PathVariable Long id) {

    Optional<UserResponseDTO> user =
            userService.getUserById(id);

    if (user.isPresent()) {
        return ResponseEntity.ok(user.get());
    }

    return ResponseEntity.notFound().build();
}
}