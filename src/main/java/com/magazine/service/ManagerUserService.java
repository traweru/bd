package com.magazine.service;

import com.magazine.dto.UpdateUserRequest;
import com.magazine.dto.UserDTO;
import com.magazine.entity.User;
import com.magazine.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManagerUserService {
    
    private final UserRepository userRepository;
    
    public ManagerUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        return toDTO(user);
    }
    
    @Transactional
    public UserDTO updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            // Проверяем, что новый email не занят другим пользователем
            userRepository.findByEmail(request.getEmail()).ifPresent(existingUser -> {
                if (!existingUser.getId().equals(id)) {
                    throw new RuntimeException("Пользователь с таким email уже существует");
                }
            });
            user.setEmail(request.getEmail());
        }
        if (request.getFirstName() != null) user.setFirstName(request.getFirstName());
        if (request.getLastName() != null) user.setLastName(request.getLastName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        
        user = userRepository.save(user);
        return toDTO(user);
    }
    
    public UserDTO updateUserRoles(Long id, java.util.Set<User.Role> roles) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        // Защита: тестовый аккаунт не может снять с себя роль MANAGER
        String testManagerEmail = "manager@magazine.com";
        if (testManagerEmail.equals(user.getEmail())) {
            // Если пытаются убрать роль MANAGER, добавляем её обратно
            if (!roles.contains(User.Role.MANAGER)) {
                roles = new java.util.HashSet<>(roles);
                roles.add(User.Role.MANAGER);
            }
        }
        
        user.setRoles(roles);
        user = userRepository.save(user);
        return toDTO(user);
    }
    
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Пользователь не найден");
        }
        userRepository.deleteById(id);
    }
    
    private UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPhone(user.getPhone());
        dto.setRoles(user.getRoles());
        return dto;
    }
}
