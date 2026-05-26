package com.example.bai2_ss10.service.imp;

import com.example.bai2_ss10.exception.ResourceNotFoundException;
import com.example.bai2_ss10.model.dto.OrderRequestDTO;
import com.example.bai2_ss10.model.entity.Order;
import com.example.bai2_ss10.model.entity.User;
import com.example.bai2_ss10.repository.OrderRepository;
import com.example.bai2_ss10.repository.UserRepository;
import com.example.bai2_ss10.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Order createOrder(OrderRequestDTO request) {

        log.info("Tạo order cho userId={}", request.getUserId());

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user");
                    return new ResourceNotFoundException("User không tồn tại");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        log.info("Order tạo thành công trạng thái=PENDING");

        return orderRepository.save(order);
    }
}
