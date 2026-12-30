package com.example.cart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name="product")
@AllArgsConstructor
@NoArgsConstructor
public class product_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer product_id;
    private String product_name;
    private String description;
    private Integer quantity_of_product;
    @Column(precision = 12, scale = 2) //ilakkam 12i dashama sthana 2i
    private BigDecimal price;
    private String image_path;


}
