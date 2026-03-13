package com.example.ComplainSupportTicket.service.impl;

import com.example.ComplainSupportTicket.model.User;
import com.example.ComplainSupportTicket.model.Village;
import com.example.ComplainSupportTicket.repository.UserRepository;
import com.example.ComplainSupportTicket.repository.VillageRepository;
import com.example.ComplainSupportTicket.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final VillageRepository villageRepository;

    @Override
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }

        // Handle village lookup if provided
        if (user.getVillage() != null) {
            Village village = null;
            if (user.getVillage().getVillageId() != null) {
                village = villageRepository.findById(user.getVillage().getVillageId())
                        .orElseThrow(() -> new RuntimeException(
                                "Village not found with ID: " + user.getVillage().getVillageId()));
            } else if (user.getVillage().getCode() != null) {
                village = villageRepository.findByCode(user.getVillage().getCode())
                        .orElseThrow(() -> new RuntimeException(
                                "Village not found with code: " + user.getVillage().getCode()));
            } else if (user.getVillage().getName() != null) {
                village = villageRepository.findByName(user.getVillage().getName())
                        .orElseThrow(() -> new RuntimeException(
                                "Village not found with name: " + user.getVillage().getName()));
            }
            user.setVillage(village);
        }

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        user.setPassword(userDetails.getPassword());
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public List<User> findUsersByProvince(Long code, String name) {
        return userRepository.findUsersByProvince(code, name);
    }

    @Override
    public List<User> findUsersByDistrict(Long code, String name) {
        return userRepository.findUsersByDistrict(code, name);
    }

    @Override
    public List<User> findUsersBySector(Long code, String name) {
        return userRepository.findUsersBySector(code, name);
    }

    @Override
    public List<User> findUsersByCell(Long code, String name) {
        return userRepository.findUsersByCell(code, name);
    }

    @Override
    public List<User> findUsersByVillage(Long code, String name) {
        return userRepository.findUsersByVillage(code, name);
    }
}
