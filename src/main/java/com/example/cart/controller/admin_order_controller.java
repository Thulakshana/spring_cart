
package com.example.cart.controller;

import com.example.cart.dto.response_dto.admin_order_response_dto;
import com.example.cart.service.order_service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/orders")
@RequiredArgsConstructor
public class admin_order_controller {

    private final order_service order_service;


    // VIEW ALL ORDERS
    @GetMapping("/all")
    public ResponseEntity<List<admin_order_response_dto>>
    get_all_orders() {

        return ResponseEntity.ok(
                order_service.get_all_orders()
        );
    }


    // CONFIRM ORDER
    @PutMapping("/confirm/{order_id}")
    public ResponseEntity<String> confirm_order(
            @PathVariable Integer order_id) {

        return ResponseEntity.ok(
                order_service.confirm_order(order_id)
        );
    }


    // CANCEL ORDER
    @PutMapping("/cancel/{order_id}")
    public ResponseEntity<String> cancel_order(
            @PathVariable Integer order_id) {

        return ResponseEntity.ok(
                order_service.cancel_order(order_id)
        );
    }

}
