package com.example.bai2_ss10.controller;

import com.example.bai2_ss10.model.dto.OrderRequestDTO;
import com.example.bai2_ss10.model.entity.Order;
import com.example.bai2_ss10.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order create(
            @Valid @RequestBody OrderRequestDTO request
    ) {

        return orderService.createOrder(request);
    }
}
