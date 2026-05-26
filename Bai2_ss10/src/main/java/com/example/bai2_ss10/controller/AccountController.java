package com.example.bai2_ss10.controller;

import com.example.bai2_ss10.model.dto.AccountRequestDTO;
import com.example.bai2_ss10.model.entity.UserAccount;
import com.example.bai2_ss10.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount create(
            @Valid @RequestBody AccountRequestDTO request
    ) {

        return accountService.createAccount(request);
    }
}
