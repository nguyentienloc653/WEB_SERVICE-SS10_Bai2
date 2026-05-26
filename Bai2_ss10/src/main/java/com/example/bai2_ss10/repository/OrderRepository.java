package com.example.bai2_ss10.repository;

import com.example.bai2_ss10.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}