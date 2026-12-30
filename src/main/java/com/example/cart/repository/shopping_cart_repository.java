
package com.example.cart.repository;

import com.example.cart.entity.shopping_cart_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface shopping_cart_repository extends JpaRepository<shopping_cart_entity, Integer> {

    Optional<shopping_cart_entity> findByUser_Username(String username);
}
