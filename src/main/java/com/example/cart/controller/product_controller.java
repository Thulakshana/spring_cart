package com.example.cart.controller;

import com.example.cart.entity.product_entity;
import com.example.cart.service.product_service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class product_controller {

    private final product_service pr_service;

    @PostMapping(value = "/add",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> add_product(@RequestParam("product_name")String product_name,@RequestParam("description")String description,@RequestParam("quantity_of_product") Integer quantity_of_product, @RequestParam("price") BigDecimal price, @RequestParam("image") MultipartFile image){
        try{
            product_entity result=pr_service.add_product(product_name,description,quantity_of_product,price,image);

            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        }catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }catch (IOException e){
            return ResponseEntity.internalServerError().body("image upload faila");
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<product_entity>> get_all_products() {
        return ResponseEntity.ok(pr_service.get_all_products()
        );
    }



}
