package com.example.ComplainSupportTicket.controller;

import com.example.ComplainSupportTicket.model.User;
import com.example.ComplainSupportTicket.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        try {
            return ResponseEntity.ok(userService.updateUser(id, userDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/province")
    public ResponseEntity<List<User>> findByProvince(
            @RequestParam(required = false) Long code,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(userService.findUsersByProvince(code, name));
    }

    @GetMapping("/search/district")
    public ResponseEntity<List<User>> findByDistrict(
            @RequestParam(required = false) Long code,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(userService.findUsersByDistrict(code, name));
    }

    @GetMapping("/search/sector")
    public ResponseEntity<List<User>> findBySector(
            @RequestParam(required = false) Long code,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(userService.findUsersBySector(code, name));
    }

    @GetMapping("/search/cell")
    public ResponseEntity<List<User>> findByCell(
            @RequestParam(required = false) Long code,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(userService.findUsersByCell(code, name));
    }

    @GetMapping("/search/village")
    public ResponseEntity<List<User>> findByVillage(
            @RequestParam(required = false) Long code,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(userService.findUsersByVillage(code, name));
    }
}
