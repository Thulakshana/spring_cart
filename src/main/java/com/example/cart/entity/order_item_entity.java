
package com.example.cart.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "order_item")
public class order_item_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer order_item_id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private customer_order_entity order;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private product_entity product;

    private String product_name;

    @Column(precision = 12, scale = 2)
    private BigDecimal price;

    private Integer quantity;

    @Column(precision = 12, scale = 2)
    private BigDecimal subtotal;
}
