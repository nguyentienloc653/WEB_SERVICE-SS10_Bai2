package com.example.bai2_ss10.service;

import com.example.bai2_ss10.model.dto.OrderRequestDTO;
import com.example.bai2_ss10.model.entity.Order;

public interface OrderService {
    Order createOrder(OrderRequestDTO request);
}
