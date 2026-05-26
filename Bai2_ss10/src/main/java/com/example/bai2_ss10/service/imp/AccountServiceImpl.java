package com.example.bai2_ss10.service.imp;

import com.example.bai2_ss10.exception.ResourceNotFoundException;
import com.example.bai2_ss10.model.dto.AccountRequestDTO;
import com.example.bai2_ss10.model.entity.User;
import com.example.bai2_ss10.model.entity.UserAccount;
import com.example.bai2_ss10.repository.UserAccountRepository;
import com.example.bai2_ss10.repository.UserRepository;
import com.example.bai2_ss10.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    @Override
    public UserAccount createAccount(AccountRequestDTO request) {

        log.info("Tạo tài khoản cho userId={}", request.getUserId());

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user id={}", request.getUserId());
                    return new ResourceNotFoundException("User không tồn tại");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        log.info("Tạo tài khoản thành công");

        return accountRepository.save(account);
    }
}
