package com.example.bai3.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SecurityAspect {
    @Before("@annotation(com.example.bai3.annotation.RequiresOTP)")
    public void verifyOtp(JoinPoint joinPoint) {
        // Lấy OTP
        String otp = (String) joinPoint.getArgs()[joinPoint.getArgs().length - 1];
        // Giả sủ OTP đúng là 123456
        if (!otp.equals("123456")) {
            // Nếu sai ném ra ngoại lệ
            throw new RuntimeException("OTP không hợp lệ");
        }
    }
}
