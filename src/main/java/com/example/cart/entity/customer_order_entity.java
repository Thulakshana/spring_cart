
package com.example.cart.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "customer_order")
public class customer_order_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer order_id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private register_entity user;

    @Column(nullable = false, length = 500)
    private String delivery_address;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total_amount;

    @Column(nullable = false)
    private String order_status = "PENDING";

    private LocalDateTime created_at = LocalDateTime.now();

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<order_item_entity> order_items = new ArrayList<>();
}
