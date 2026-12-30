package com.example.cart.repository;

import com.example.cart.entity.notification_entity;
import com.example.cart.entity.register_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface notification_repository
        extends JpaRepository<notification_entity, Integer> {

    @Query("SELECT n FROM notification_entity n " +
            "WHERE n.user = :user " +
            "ORDER BY n.created_at DESC")
    List<notification_entity> getUserNotifications(
            @Param("user") register_entity user
    );

    @Query("SELECT n FROM notification_entity n " +
            "WHERE n.notification_id = :notification_id " +
            "AND n.user.username = :username")
    Optional<notification_entity> getUserNotification(
            @Param("notification_id") Integer notification_id,
            @Param("username") String username
    );
}