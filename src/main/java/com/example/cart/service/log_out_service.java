package com.example.cart.service;

import com.example.cart.entity.blacklist_entity;
import com.example.cart.repository.blacklist_repository;
import com.example.cart.security.jwt_utill;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class log_out_service {

    private final blacklist_repository black_repo;
    private final jwt_utill utill_file;

    public void log_out(String token){

        //validate token
        if(!utill_file.validation_token(token)){
            throw new RuntimeException("invalid token");
        }

        //add token to blacklist
        blacklist_entity revoked=new blacklist_entity();

        revoked.setToken(token);

        black_repo.save(revoked);

    }
}
