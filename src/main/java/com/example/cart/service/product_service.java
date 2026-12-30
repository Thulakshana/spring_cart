package com.example.cart.service;

import com.example.cart.entity.product_entity;
import com.example.cart.repository.product_repository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class product_service {

    private final product_repository product_repo;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    public product_entity add_product(String product_name, String description, Integer quantity_of_product, BigDecimal price, MultipartFile image)throws IOException{

        if(product_name==null||product_name.isBlank()){
            throw new IllegalArgumentException("product name is empty");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is required");
        }
        if (quantity_of_product == null || quantity_of_product <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid price");
        }

        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Image is required");
        }

        // Validate image type

        String contentType = image.getContentType();

        String extension;

        if ("image/jpeg".equals(contentType)) {

            extension = ".jpg";

        } else if ("image/png".equals(contentType)) {

            extension = ".png";

        } else if ("image/webp".equals(contentType)) {

            extension = ".webp";

        } else {

            throw new IllegalArgumentException(
                    "Only JPG, PNG and WEBP images are allowed"
            );

        }

        // Create upload folder

        Path uploadpath = Path.of(uploadDir)
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(uploadpath);


        // Generate unique image name

        String imagename = UUID.randomUUID() + extension;


        // Save image

        Path imagelocation = uploadpath.resolve(imagename);

        image.transferTo(imagelocation.toFile());


        product_entity product=new product_entity();

        product.setProduct_name(product_name);
        product.setDescription(description);
        product.setQuantity_of_product(quantity_of_product);
        product.setPrice(price);
        product.setImage_path("uploads/" + imagename);

        return product_repo.save(product);




    }

    public List<product_entity> get_all_products() {
        return product_repo.findAll();
    }



}
