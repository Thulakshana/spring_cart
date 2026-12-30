
package com.example.cart.repository;

import com.example.cart.entity.order_item_entity;
import com.example.cart.entity.customer_order_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface order_item_repository
        extends JpaRepository<order_item_entity, Integer> {

    List<order_item_entity> findByOrder(customer_order_entity order);
}
