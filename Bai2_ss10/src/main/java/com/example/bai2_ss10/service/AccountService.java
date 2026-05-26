package com.example.bai2_ss10.service;

import com.example.bai2_ss10.model.dto.AccountRequestDTO;
import com.example.bai2_ss10.model.entity.UserAccount;

public interface AccountService {

    UserAccount createAccount(AccountRequestDTO request);
}