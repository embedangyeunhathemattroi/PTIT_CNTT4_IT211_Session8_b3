package com.example.javaservice_ss8_b3.repository;

import com.example.javaservice_ss8_b3.model.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {
}