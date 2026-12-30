package com.example.cart.dto.request_dto;

import lombok.Data;

@Data
public class register_request_dto {

    private String full_name;
    private Integer age;
    private String user_role;
    private String username;
    private String password;

}
