
package com.example.cart.dto.response_dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class admin_order_response_dto {

    private Integer order_id;
    private String username;
    private String delivery_address;
    private BigDecimal total_amount;
    private String order_status;
    private LocalDateTime created_at;

    private List<order_item_detail_response_dto> items;
}
