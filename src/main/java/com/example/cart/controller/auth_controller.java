package com.example.cart.controller;

import com.example.cart.dto.request_dto.loging_request_dto;
import com.example.cart.dto.request_dto.register_request_dto;
import com.example.cart.dto.response_dto.loging_response_dto;
import com.example.cart.dto.response_dto.register_response_dto;
import com.example.cart.service.loging_service;
import com.example.cart.service.register_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
@AllArgsConstructor
public class auth_controller {
    private final register_service reg_ser;
    private final loging_service log_ser;

    @PostMapping("/register")
    public ResponseEntity<register_response_dto>register_user(@RequestBody register_request_dto reg_user){
        return reg_ser.add_user(reg_user);
    }

    @PostMapping("/loging")
    public ResponseEntity<loging_response_dto>loging_user(@RequestBody loging_request_dto pass_username){
        return ResponseEntity.ok(log_ser.loging(pass_username));
    }


}
