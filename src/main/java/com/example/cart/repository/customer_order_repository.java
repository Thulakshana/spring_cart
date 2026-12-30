package com.example.cart.repository;

import com.example.cart.entity.customer_order_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface customer_order_repository
        extends JpaRepository<customer_order_entity, Integer> {

    @Query("SELECT o FROM customer_order_entity o " +
            "WHERE o.user.username = :username " +
            "ORDER BY o.created_at DESC")
    List<customer_order_entity> getUserOrders(
            @Param("username") String username
    );
}