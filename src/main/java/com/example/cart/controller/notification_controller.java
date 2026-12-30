package com.example.cart.controller;

import com.example.cart.dto.notification_response_dto;
import com.example.cart.service.notification_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/notifications")
@AllArgsConstructor
public class notification_controller {

    private final notification_service notification_service;

    // Get logged user's notifications
    @GetMapping("/my-notifications")
    public ResponseEntity<List<notification_response_dto>>
    get_my_notifications(Principal principal) {

        List<notification_response_dto> notifications =
                notification_service.get_my_notifications(
                        principal.getName()
                );

        return ResponseEntity.ok(notifications);
    }

    // Mark notification as read
    @PutMapping("/read/{notification_id}")
    public ResponseEntity<String> mark_as_read(
            @PathVariable Integer notification_id,
            Principal principal) {

        String response = notification_service.mark_as_read(
                notification_id,
                principal.getName()
        );

        return ResponseEntity.ok(response);
    }
}