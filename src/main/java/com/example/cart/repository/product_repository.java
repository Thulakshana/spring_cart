package com.example.cart.repository;

import com.example.cart.entity.product_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface product_repository extends JpaRepository<product_entity,Integer> {


}
