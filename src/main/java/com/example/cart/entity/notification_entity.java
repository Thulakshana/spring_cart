
package com.example.cart.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "notification")
public class notification_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer notification_id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private register_entity user;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private customer_order_entity order;

    @Column(nullable = false, length = 500)
    private String message;

    @Column(name = "is_read")
    private boolean read = false;

    private LocalDateTime created_at = LocalDateTime.now();
}
