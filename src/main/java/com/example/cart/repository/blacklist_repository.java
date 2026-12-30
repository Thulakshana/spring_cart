package com.example.cart.repository;

import com.example.cart.entity.blacklist_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface blacklist_repository extends JpaRepository<blacklist_entity,Integer> {
    boolean existsByToken(String token);
}
