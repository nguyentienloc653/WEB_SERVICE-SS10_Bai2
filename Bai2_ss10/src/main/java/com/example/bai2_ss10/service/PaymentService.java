package com.example.bai2_ss10.service;

import com.example.bai2_ss10.model.dto.PaymentRequestDTO;

public interface PaymentService {
    String pay(PaymentRequestDTO request);
}
