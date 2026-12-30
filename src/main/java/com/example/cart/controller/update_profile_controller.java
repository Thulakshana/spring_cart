package com.example.cart.controller;

import com.example.cart.dto.request_dto.update_profile_request_dto;
import com.example.cart.dto.response_dto.update_profile_response_dto;
import com.example.cart.service.update_profile_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
@AllArgsConstructor
public class update_profile_controller {

    private final update_profile_service pro_ser;

    @PutMapping("/update")

    public ResponseEntity<update_profile_response_dto>update_profile(@RequestBody update_profile_request_dto user_details){

        Authentication auth= SecurityContextHolder.getContext().getAuthentication();

        String username=auth.getName();

        //update profile
        return ResponseEntity.ok(pro_ser.update_profile(username,user_details));


    }


}
