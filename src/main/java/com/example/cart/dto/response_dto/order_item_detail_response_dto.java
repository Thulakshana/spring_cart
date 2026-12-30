package com.example.cart.dto.response_dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class order_item_detail_response_dto {

    private Integer product_id;
    private String product_name;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal subtotal;
}