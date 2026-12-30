
package com.example.cart.controller;

import com.example.cart.dto.request_dto.checkout_request_dto;
import com.example.cart.dto.response_dto.*;
import com.example.cart.service.order_service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class order_controller {

    private final order_service order_service;


    // USER - CHECKOUT
    @PostMapping("/checkout")
    public ResponseEntity<order_response_dto> checkout(
            @RequestBody checkout_request_dto request,
            Authentication authentication) {

        order_response_dto response =
                order_service.checkout(
                        authentication.getName(),
                        request.getDelivery_address()
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // USER - MY ORDERS
    @GetMapping("/my-orders")
    public ResponseEntity<List<order_history_response_dto>>
    get_my_orders(Authentication authentication) {

        return ResponseEntity.ok(
                order_service.get_my_orders(
                        authentication.getName()
                )
        );
    }


}
