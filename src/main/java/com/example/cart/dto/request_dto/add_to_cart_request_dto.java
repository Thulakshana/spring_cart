
package com.example.cart.dto.request_dto;

import lombok.Data;

@Data
public class add_to_cart_request_dto {

    private Integer product_id;

    private Integer quantity;
}
