package com.example.javaservice_ss8_b3.model.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RefundRequest {

    @NotBlank
    @Pattern(
            regexp = "^[A-Z0-9]+$",
            message = "Transaction code không hợp lệ"
    )
    private String transactionCode;

    @Positive
    private Double amount;
}