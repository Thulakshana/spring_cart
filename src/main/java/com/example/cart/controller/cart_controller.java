
package com.example.cart.controller;

import com.example.cart.dto.request_dto.add_to_cart_request_dto;
import com.example.cart.dto.request_dto.update_cart_request_dto;
import com.example.cart.dto.response_dto.cart_item_response_dto;
import com.example.cart.dto.response_dto.cart_response_dto;
import com.example.cart.service.cart_service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class cart_controller {

    private final cart_service cart_ser;


    // Add product to cart
    @PostMapping("/add")
    public ResponseEntity<cart_item_response_dto> add_to_cart(
            @RequestBody add_to_cart_request_dto request,
            Authentication authentication) {

        return ResponseEntity.ok(
                cart_ser.add_to_cart(
                        authentication.getName(),
                        request.getProduct_id(),
                        request.getQuantity()
                )
        );
    }


    // Get logged-in user's cart
    @GetMapping("/my-cart")
    public ResponseEntity<cart_response_dto> get_cart(
            Authentication authentication) {

        return ResponseEntity.ok(
                cart_ser.get_cart(authentication.getName())
        );
    }


    // Update cart item quantity
    @PutMapping("/update/{item_id}")
    public ResponseEntity<cart_item_response_dto> update_quantity(
            @PathVariable Integer item_id,
            @RequestBody update_cart_request_dto request,
            Authentication authentication) {

        return ResponseEntity.ok(
                cart_ser.update_quantity(
                        authentication.getName(),
                        item_id,
                        request.getQuantity()
                )
        );
    }


    // Remove cart item
    @DeleteMapping("/remove/{item_id}")
    public ResponseEntity<String> remove_item(
            @PathVariable Integer item_id,
            Authentication authentication) {

        cart_ser.remove_item(
                authentication.getName(),
                item_id
        );

        return ResponseEntity.ok(
                "Product removed from cart"
        );
    }
}
