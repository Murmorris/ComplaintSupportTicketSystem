package com.example.ComplainSupportTicket.controller;

import com.example.ComplainSupportTicket.model.UserDetail;
import com.example.ComplainSupportTicket.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user-details")
@RequiredArgsConstructor
public class UserDetailController {
    private final UserDetailService userDetailService;

    @PostMapping
    public ResponseEntity<UserDetail> saveUserDetail(@RequestBody UserDetail userDetail) {
        return ResponseEntity.ok(userDetailService.saveUserDetail(userDetail));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDetail> getUserDetailById(@PathVariable Long id) {
        return userDetailService.getUserDetailById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
