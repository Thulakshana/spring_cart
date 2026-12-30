
package com.example.cart.repository;

import com.example.cart.entity.cart_item_entity;
import com.example.cart.entity.product_entity;
import com.example.cart.entity.shopping_cart_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface cart_item_repository extends JpaRepository<cart_item_entity, Integer> {

    Optional<cart_item_entity> findByCartAndProduct(shopping_cart_entity cart, product_entity product);
}
