
package com.example.cart.service;

import com.example.cart.dto.request_dto.add_to_cart_request_dto;
import com.example.cart.dto.response_dto.cart_item_response_dto;
import com.example.cart.dto.response_dto.cart_response_dto;
import com.example.cart.entity.*;
import com.example.cart.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class cart_service {

    private final register_repository reg_repo;
    private final product_repository product_repo;
    private final shopping_cart_repository cart_repo;
    private final cart_item_repository item_repo;


    // Get existing cart or create new cart
    private shopping_cart_entity get_user_cart(String username) {

        return cart_repo.findByUser_Username(username)
                .orElseGet(() -> {

                    register_entity user = reg_repo
                            .findByUsername(username)
                            .orElseThrow(() ->
                                    new RuntimeException("User not found"));

                    shopping_cart_entity cart =
                            new shopping_cart_entity();

                    cart.setUser(user);

                    return cart_repo.save(cart);
                });
    }


    // Convert cart item to response DTO
    private cart_item_response_dto convert_item(
            cart_item_entity item) {

        product_entity product = item.getProduct();

        BigDecimal subtotal = product.getPrice()
                .multiply(BigDecimal.valueOf(
                        item.getQuantity()
                ));

        return new cart_item_response_dto(
                item.getCart_item_id(),
                product.getProduct_id(),
                product.getProduct_name(),
                product.getDescription(),
                product.getPrice(),
                item.getQuantity(),
                subtotal,
                product.getImage_path()
        );
    }


    // Add product to cart
    @Transactional
    public cart_item_response_dto add_to_cart(
            String username,
            Integer product_id,
            Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Invalid quantity"
            );
        }

        shopping_cart_entity cart =
                get_user_cart(username);

        product_entity product = product_repo
                .findById(product_id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        cart_item_entity item = item_repo
                .findByCartAndProduct(cart, product)
                .orElse(null);

        int current_quantity =
                item == null ? 0 : item.getQuantity();

        int new_quantity = current_quantity + quantity;

        if (new_quantity >
                product.getQuantity_of_product()) {

            throw new IllegalArgumentException(
                    "Insufficient stock available"
            );
        }

        // Deduct available stock
        product.setQuantity_of_product(
                product.getQuantity_of_product() - quantity
        );

        product_repo.save(product);

        // Create new cart item or update existing one
        if (item == null) {

            item = new cart_item_entity();

            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(quantity);

        } else {

            item.setQuantity(new_quantity);
        }

        cart_item_entity saved = item_repo.save(item);

        return convert_item(saved);
    }


    // View user's cart
    @Transactional
    public cart_response_dto get_cart(String username) {

        shopping_cart_entity cart =
                get_user_cart(username);

        List<cart_item_response_dto> items =
                item_repo.findAll()
                        .stream()
                        .filter(item ->
                                item.getCart().getCart_id()
                                        .equals(cart.getCart_id()))
                        .map(this::convert_item)
                        .toList();

        BigDecimal total = items.stream()
                .map(cart_item_response_dto::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new cart_response_dto(
                cart.getCart_id(),
                items,
                total
        );
    }


    // Update cart quantity
    @Transactional
    public cart_item_response_dto update_quantity(
            String username,
            Integer item_id,
            Integer new_quantity) {

        if (new_quantity == null || new_quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        shopping_cart_entity cart =
                get_user_cart(username);

        cart_item_entity item = item_repo
                .findById(item_id)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        // Check item belongs to logged-in user's cart
        if (!item.getCart().getCart_id()
                .equals(cart.getCart_id())) {

            throw new RuntimeException(
                    "Cart item does not belong to this user"
            );
        }

        product_entity product = item.getProduct();

        int old_quantity = item.getQuantity();

        int difference = new_quantity - old_quantity;

        if (difference > 0) {

            // Increase quantity: deduct stock
            if (difference >
                    product.getQuantity_of_product()) {

                throw new IllegalArgumentException(
                        "Insufficient stock available"
                );
            }

            product.setQuantity_of_product(
                    product.getQuantity_of_product() - difference
            );

        } else if (difference < 0) {

            // Decrease quantity: return stock
            product.setQuantity_of_product(
                    product.getQuantity_of_product() - difference
            );
        }

        item.setQuantity(new_quantity);

        product_repo.save(product);

        cart_item_entity saved = item_repo.save(item);

        return convert_item(saved);
    }


    // Remove product from cart
    @Transactional
    public void remove_item(
            String username,
            Integer item_id) {

        shopping_cart_entity cart =
                get_user_cart(username);

        cart_item_entity item = item_repo
                .findById(item_id)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        if (!item.getCart().getCart_id()
                .equals(cart.getCart_id())) {

            throw new RuntimeException(
                    "Cart item does not belong to this user"
            );
        }

        product_entity product = item.getProduct();

        // Return reserved stock
        product.setQuantity_of_product(
                product.getQuantity_of_product()
                        + item.getQuantity()
        );

        product_repo.save(product);

        item_repo.delete(item);
    }
}
