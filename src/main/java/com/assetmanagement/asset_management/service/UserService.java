package com.assetmanagement.asset_management.service;

import com.assetmanagement.asset_management.dto.UserResponseDTO;
import com.assetmanagement.asset_management.entity.User;
import com.assetmanagement.asset_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getUsername(),
                        user.getRole(),
                        user.getEnabled()
                ))
                .toList();
    }

    public Optional<UserResponseDTO> getUserById(Long id) {

    return userRepository.findById(id)
            .map(user -> new UserResponseDTO(
                    user.getId(),
                    user.getUsername(),
                    user.getRole(),
                    user.getEnabled()
            ));
}
}