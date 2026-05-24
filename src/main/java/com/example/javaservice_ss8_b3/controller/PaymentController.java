package com.example.javaservice_ss8_b3.controller;


import com.example.javaservice_ss8_b3.model.dto.request.PaymentRequest;
import com.example.javaservice_ss8_b3.model.dto.request.RefundRequest;
import com.example.javaservice_ss8_b3.model.dto.response.ApiDataResponse;
import com.example.javaservice_ss8_b3.service.PaymentService;
import jakarta.transaction.Transaction;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<ApiDataResponse<?>> domesticPayment(
            @Valid @RequestBody PaymentRequest request
    ) {

        Transaction transaction =
                paymentService.processDomesticPayment(
                        request.getAmount(),
                        request.getCurrency()
                );

        ApiDataResponse<?> response =
                ApiDataResponse.builder()
                        .success(true)
                        .message("Domestic payment success")
                        .data(transaction)
                        .httpStatus(HttpStatus.OK)
                        .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/international")
    public ResponseEntity<ApiDataResponse<?>> internationalPayment(
            @RequestHeader("X-OTP") String otp,
            @Valid @RequestBody PaymentRequest request
    ) {

        Transaction transaction =
                paymentService.processInternationalPayment(
                        request.getAmount(),
                        request.getCurrency()
                );

        ApiDataResponse<?> response =
                ApiDataResponse.builder()
                        .success(true)
                        .message("International payment success")
                        .data(transaction)
                        .httpStatus(HttpStatus.OK)
                        .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/refund")
    public ResponseEntity<ApiDataResponse<?>> refund(
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody RefundRequest request
    ) {

        Transaction transaction =
                paymentService.processRefund(
                        request.getTransactionCode(),
                        request.getAmount()
                );

        ApiDataResponse<?> response =
                ApiDataResponse.builder()
                        .success(true)
                        .message("Refund success")
                        .data(transaction)
                        .httpStatus(HttpStatus.OK)
                        .build();

        return ResponseEntity.ok(response);
    }
}