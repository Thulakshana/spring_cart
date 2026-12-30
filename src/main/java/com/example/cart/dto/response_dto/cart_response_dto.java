
package com.example.cart.dto.response_dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class cart_response_dto {

    private Integer cart_id;

    private List<cart_item_response_dto> items;

    private BigDecimal total_amount;
}
