package com.example.bai2_ss10.controller;

import com.example.bai2_ss10.model.dto.PaymentRequestDTO;
import com.example.bai2_ss10.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @Valid @RequestBody PaymentRequestDTO request
    ) {

        return paymentService.pay(request);
    }
}
