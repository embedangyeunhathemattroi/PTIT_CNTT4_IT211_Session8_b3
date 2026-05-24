package com.example.javaservice_ss8_b3.service.impl;

import com.example.javaservice_ss8_b3.annotation.RequireManagerApproval;
import com.example.javaservice_ss8_b3.annotation.RequireOtp;
import com.example.javaservice_ss8_b3.model.entity.Transaction;
import com.example.javaservice_ss8_b3.repository.TransactionRepository;
import com.example.javaservice_ss8_b3.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final TransactionRepository transactionRepository;

    @Override
    public Transaction processDomesticPayment(
            Double amount,
            String currency
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode("DOM-" + System.currentTimeMillis())
                .amount(amount)
                .currency(currency)
                .type("DOMESTIC")
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @RequireOtp
    public Transaction processInternationalPayment(
            Double amount,
            String currency
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode("INT-" + System.currentTimeMillis())
                .amount(amount)
                .currency(currency)
                .type("INTERNATIONAL")
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @RequireManagerApproval
    public Transaction processRefund(
            String transactionCode,
            Double amount
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode(transactionCode)
                .amount(amount)
                .currency("VND")
                .type("REFUND")
                .build();

        return transactionRepository.save(transaction);
    }
}