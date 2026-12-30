package com.example.cart.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class notification_response_dto {

    private Integer notification_id;
    private Integer order_id;
    private String message;
    private boolean read;
    private LocalDateTime created_at;
}