package com.example.cart.repository;

import com.example.cart.entity.register_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface register_repository extends JpaRepository<register_entity,Integer> {

    Optional<register_entity> findByUsername(String username);
}
