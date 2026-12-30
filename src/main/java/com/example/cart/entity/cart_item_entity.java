
package com.example.cart.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cart_item", uniqueConstraints = {@UniqueConstraint(columnNames = {"cart_id", "product_id"})})
public class cart_item_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cart_item_id;

    @ManyToOne
    @JoinColumn(name = "cart_id", nullable = false)
    private shopping_cart_entity cart;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private product_entity product;

    @Column(nullable = false)
    private Integer quantity;
}
