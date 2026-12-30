package com.example.cart.service;

import com.example.cart.dto.notification_response_dto;
import com.example.cart.entity.notification_entity;
import com.example.cart.entity.register_entity;
import com.example.cart.repository.notification_repository;
import com.example.cart.repository.register_repository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class notification_service {

    private final notification_repository notification_repo;
    private final register_repository register_repo;

    // Get logged user's notifications
    public List<notification_response_dto> get_my_notifications(
            String username) {

        register_entity user = register_repo.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        List<notification_entity> notifications =
                notification_repo.getUserNotifications(user);

        return notifications.stream().map(notification -> {

            notification_response_dto dto =
                    new notification_response_dto();

            dto.setNotification_id(notification.getNotification_id());

            if (notification.getOrder() != null) {
                dto.setOrder_id(
                        notification.getOrder().getOrder_id()
                );
            }

            dto.setMessage(notification.getMessage());
            dto.setRead(notification.isRead());
            dto.setCreated_at(notification.getCreated_at());

            return dto;

        }).toList();
    }

    // Mark notification as read
    public String mark_as_read(
            Integer notification_id,
            String username) {

        notification_entity notification =
                notification_repo.getUserNotification(
                        notification_id, username
                ).orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        notification.setRead(true);

        notification_repo.save(notification);

        return "Notification marked as read";
    }
}