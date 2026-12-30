
package com.example.cart.service;

import com.example.cart.dto.response_dto.*;
import com.example.cart.entity.*;
import com.example.cart.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class order_service {

    private final register_repository reg_repo;
    private final shopping_cart_repository cart_repo;
    private final cart_item_repository item_repo;
    private final customer_order_repository order_repo;
    private final product_repository product_repo;
    private final notification_repository notification_repo;


    // CHECKOUT
    @Transactional
    public order_response_dto checkout(
            String username,
            String delivery_address) {

        if (delivery_address == null ||
                delivery_address.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Delivery address is required"
            );
        }

        register_entity user = reg_repo
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        shopping_cart_entity cart = cart_repo
                .findByUser_Username(username)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));

        List<cart_item_entity> cart_items =
                item_repo.findAll()
                        .stream()
                        .filter(item ->
                                item.getCart().getCart_id()
                                        .equals(cart.getCart_id()))
                        .toList();

        if (cart_items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Your cart is empty"
            );
        }

        customer_order_entity order =
                new customer_order_entity();

        order.setUser(user);
        order.setDelivery_address(
                delivery_address.trim()
        );
        order.setOrder_status("PENDING");
        order.setCreated_at(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (cart_item_entity cart_item : cart_items) {

            product_entity product =
                    cart_item.getProduct();

            order_item_entity order_item =
                    new order_item_entity();

            order_item.setOrder(order);
            order_item.setProduct(product);
            order_item.setProduct_name(
                    product.getProduct_name()
            );
            order_item.setPrice(product.getPrice());
            order_item.setQuantity(
                    cart_item.getQuantity()
            );

            BigDecimal subtotal =
                    product.getPrice().multiply(
                            BigDecimal.valueOf(
                                    cart_item.getQuantity()
                            )
                    );

            order_item.setSubtotal(subtotal);

            order.getOrder_items().add(order_item);

            total = total.add(subtotal);
        }

        order.setTotal_amount(total);

        customer_order_entity saved_order =
                order_repo.save(order);

        // Stock was already deducted when adding to cart.
        // Do not restore stock when clearing cart.
        cart.getCart_items().clear();

        cart_repo.save(cart);

        return new order_response_dto(
                saved_order.getOrder_id(),
                saved_order.getDelivery_address(),
                saved_order.getTotal_amount(),
                saved_order.getOrder_status(),
                saved_order.getCreated_at()
        );
    }


    // USER - VIEW MY ORDERS
    @Transactional(readOnly = true)
    public List<order_history_response_dto> get_my_orders(
            String username) {

        List<customer_order_entity> orders =
                order_repo.getUserOrders(username);

        return orders.stream().map(order -> {

            List<order_item_detail_response_dto> items =
                    order.getOrder_items()
                            .stream()
                            .map(item ->
                                    new order_item_detail_response_dto(
                                            item.getProduct().getProduct_id(),
                                            item.getProduct_name(),
                                            item.getPrice(),
                                            item.getQuantity(),
                                            item.getSubtotal()
                                    )
                            )
                            .toList();

            return new order_history_response_dto(
                    order.getOrder_id(),
                    order.getDelivery_address(),
                    order.getTotal_amount(),
                    order.getOrder_status(),
                    order.getCreated_at(),
                    items
            );

        }).toList();
    }


    // ADMIN - VIEW ALL ORDERS
    @Transactional(readOnly = true)
    public List<admin_order_response_dto> get_all_orders() {

        List<customer_order_entity> orders =
                order_repo.findAll();

        return orders.stream().map(order -> {

            List<order_item_detail_response_dto> items =
                    order.getOrder_items()
                            .stream()
                            .map(item ->
                                    new order_item_detail_response_dto(
                                            item.getProduct().getProduct_id(),
                                            item.getProduct_name(),
                                            item.getPrice(),
                                            item.getQuantity(),
                                            item.getSubtotal()
                                    )
                            )
                            .toList();

            return new admin_order_response_dto(
                    order.getOrder_id(),
                    order.getUser().getUsername(),
                    order.getDelivery_address(),
                    order.getTotal_amount(),
                    order.getOrder_status(),
                    order.getCreated_at(),
                    items
            );

        }).toList();
    }


    // ADMIN - CONFIRM ORDER
    @Transactional
    public String confirm_order(Integer order_id) {

        customer_order_entity order =
                order_repo.findById(order_id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Order not found"
                                ));

        if (!order.getOrder_status().equals("PENDING")) {

            throw new IllegalArgumentException(
                    "Only pending orders can be confirmed"
            );
        }

        order.setOrder_status("CONFIRMED");

        // Create notification
        notification_entity notification =
                new notification_entity();

        notification.setUser(order.getUser());
        notification.setOrder(order);
        notification.setMessage(
                "Your order #" + order_id +
                        " has been confirmed."
        );
        notification.setCreated_at(LocalDateTime.now());

        notification_repo.save(notification);

        order_repo.save(order);

        return "Order confirmed successfully";
    }


    // ADMIN - CANCEL ORDER
    @Transactional
    public String cancel_order(Integer order_id) {

        customer_order_entity order =
                order_repo.findById(order_id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Order not found"
                                ));

        if (!order.getOrder_status().equals("PENDING")) {

            throw new IllegalArgumentException(
                    "Only pending orders can be cancelled"
            );
        }

        // Restore reserved product stock
        for (order_item_entity item :
                order.getOrder_items()) {

            product_entity product = item.getProduct();

            product.setQuantity_of_product(
                    product.getQuantity_of_product()
                            + item.getQuantity()
            );

            product_repo.save(product);
        }

        order.setOrder_status("CANCELLED");

        // Create notification
        notification_entity notification =
                new notification_entity();

        notification.setUser(order.getUser());
        notification.setOrder(order);
        notification.setMessage(
                "Your order #" + order_id +
                        " has been cancelled."
        );
        notification.setCreated_at(LocalDateTime.now());

        notification_repo.save(notification);

        order_repo.save(order);

        return "Order cancelled successfully";
    }

}
