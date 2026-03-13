package com.example.ComplainSupportTicket.controller;

import com.example.ComplainSupportTicket.service.DataSeederService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/seed")
@RequiredArgsConstructor
public class DataSeederController {

    private final DataSeederService dataSeederService;

    @PostMapping("/locations")
    public ResponseEntity<String> seedLocations() {
        dataSeederService.seedData();
        return ResponseEntity.ok("Administrative data seeding triggered.");
    }
}
