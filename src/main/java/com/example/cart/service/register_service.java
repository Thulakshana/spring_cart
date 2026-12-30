package com.example.cart.service;

import com.example.cart.dto.request_dto.register_request_dto;
import com.example.cart.dto.response_dto.register_response_dto;
import com.example.cart.entity.register_entity;
import com.example.cart.repository.register_repository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class register_service {
    private final register_repository reg_repo;
    private final PasswordEncoder pass_en;

    public ResponseEntity<register_response_dto>add_user(register_request_dto reg_details){

        register_entity reg=new register_entity();

        reg.setFull_name(reg_details.getFull_name());
        reg.setAge(reg_details.getAge());
        // Public registration must not allow clients to create admin accounts.
        reg.setUser_role("user");
        reg.setUsername(reg_details.getUsername());
        reg.setPassword(pass_en.encode(reg_details.getPassword()));

        register_entity saved=reg_repo.save(reg);

        register_response_dto response=new register_response_dto();

        response.setFull_name(saved.getFull_name());
        response.setAge(saved.getAge());
        response.setUser_role(saved.getUser_role());
        response.setUsername(saved.getUsername());

        return ResponseEntity.status(201).body(response);

    }




}
