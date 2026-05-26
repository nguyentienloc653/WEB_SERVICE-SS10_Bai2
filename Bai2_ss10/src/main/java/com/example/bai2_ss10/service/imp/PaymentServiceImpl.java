package com.example.bai2_ss10.service.imp;

import com.example.bai2_ss10.exception.ResourceNotFoundException;
import com.example.bai2_ss10.model.dto.PaymentRequestDTO;
import com.example.bai2_ss10.model.entity.Order;
import com.example.bai2_ss10.model.entity.UserAccount;
import com.example.bai2_ss10.repository.OrderRepository;
import com.example.bai2_ss10.repository.UserAccountRepository;
import com.example.bai2_ss10.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Override
    @Transactional
    public String pay(PaymentRequestDTO request) {

        try {
            log.info("Bắt đầu thanh toán orderId={}, userId={}, amount={}",
                    request.getOrderId(),
                    request.getUserId(),
                    request.getAmount());

            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy order");
                        return new ResourceNotFoundException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn("User {} cố thanh toán order không thuộc sở hữu",
                        request.getUserId());

                return "Order không thuộc user";
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn("Order {} đã được thanh toán trước đó",
                        order.getId());

                return "Order đã thanh toán";
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy tài khoản user");
                        return new ResourceNotFoundException("Không tìm thấy account");
                    });
            if (account.getBalance() < request.getAmount()) {
                log.warn("Tài khoản không đủ tiền userId={}",
                        request.getUserId());

                return "Không đủ số dư";
            }
            account.setBalance(
                    account.getBalance() - request.getAmount()
            );
            order.setStatus("PAID");
            accountRepository.save(account);
            orderRepository.save(order);
            log.info("Thanh toán thành công orderId={}", order.getId());
            return "Thanh toán thành công";
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi thanh toán", e);
            throw e;
        }
    }
}
