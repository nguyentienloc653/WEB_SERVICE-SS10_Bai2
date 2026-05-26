package com.example.bai2_ss10.repository;

import com.example.bai2_ss10.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}