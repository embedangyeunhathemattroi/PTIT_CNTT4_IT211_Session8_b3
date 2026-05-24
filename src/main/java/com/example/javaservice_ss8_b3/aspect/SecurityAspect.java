package com.example.javaservice_ss8_b3.aspect;


import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.example.javaservice_ss8_b3.annotation.RequireOtp;
import com.example.javaservice_ss8_b3.annotation.RequireManagerApproval;

@Aspect
@Component
@RequiredArgsConstructor
public class SecurityAspect {

    private final HttpServletRequest request;

    @Before("@annotation(requireOtp)")
    public void validateOtp(
            RequireOtp requireOtp
    ) {

        String otp = request.getHeader("X-OTP");

        if (otp == null || !otp.equals("123456")) {
            throw new SecurityException("OTP không hợp lệ");
        }
    }

    @Before("@annotation(requireManagerApproval)")
    public void validateManagerRole(
            RequireManagerApproval requireManagerApproval
    ) {

        String role = request.getHeader("X-Role");

        if (role == null ||
                !role.equalsIgnoreCase("MANAGER")) {

            throw new SecurityException(
                    "Chỉ MANAGER mới được refund");
        }
    }
}