
package com.example.cart.dto.response_dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class cart_item_response_dto {

    private Integer cart_item_id;

    private Integer product_id;

    private String product_name;

    private String description;

    private BigDecimal price;

    private Integer quantity;

    private BigDecimal subtotal;

    private String image_path;
}
