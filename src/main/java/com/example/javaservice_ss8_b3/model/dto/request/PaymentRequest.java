package com.example.javaservice_ss8_b3.model.dto.request;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentRequest {

    @NotNull
    @Positive
    private Double amount;

    @NotNull
    private String currency;
}