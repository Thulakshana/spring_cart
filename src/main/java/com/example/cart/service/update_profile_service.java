package com.example.cart.service;

import com.example.cart.dto.request_dto.update_profile_request_dto;
import com.example.cart.dto.response_dto.update_profile_response_dto;
import com.example.cart.entity.register_entity;
import com.example.cart.repository.register_repository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class update_profile_service {

    private final register_repository reg_repo;

    public update_profile_response_dto update_profile(String username, update_profile_request_dto new_data){

        //find logged user
        register_entity log_user=reg_repo.findByUsername(username).orElseThrow(()->new RuntimeException("user not found"));

        log_user.setFull_name(new_data.getFull_name()); // get new user's full name
        log_user.setAge(new_data.getAge());

        register_entity save_user=reg_repo.save(log_user); //save details

        return new update_profile_response_dto(save_user.getFull_name(),save_user.getUsername());

    }
}
