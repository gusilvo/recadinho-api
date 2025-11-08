package com.recadinho.backend.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.recadinho.backend.Models.Order.Order;

public interface OrderRepository extends JpaRepository<Order, String> {
    Optional<Order> findByPaymentId(String paymentId);
}