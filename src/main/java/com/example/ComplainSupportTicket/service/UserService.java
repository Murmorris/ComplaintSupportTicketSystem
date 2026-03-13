package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);

    List<User> getAllUsers();

    Optional<User> getUserById(Long id);

    User updateUser(Long id, User userDetails);

    void deleteUser(Long id);

    List<User> findUsersByProvince(Long code, String name);

    List<User> findUsersByDistrict(Long code, String name);

    List<User> findUsersBySector(Long code, String name);

    List<User> findUsersByCell(Long code, String name);

    List<User> findUsersByVillage(Long code, String name);
}
