
package com.example.cart.controller;

import com.example.cart.service.log_out_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/logout")
@AllArgsConstructor
public class log_out_controller {

    private final log_out_service lg_out_service;

    @PostMapping("/logged_out")
    public ResponseEntity<String> log_out_user(
            @RequestHeader(value = "Authorization", required = false)
            String header) {

        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest()
                    .body("token not found");
        }

        String token = header.substring(7);

        lg_out_service.log_out(token);

        return ResponseEntity.ok("log out successfully");
    }
}
