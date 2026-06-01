package com.re.ss7.transaction.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập user hiện tại chỉ có role là VIP
    private String currentUserRole = "VIP";

    // Pointcut toàn bộ các hàm bắt đầu bằng add trong ProductService
    @Before("execution(* com.re.ss7.transaction.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {
            // Lấy tên phương thức đang bị hoãn thực thi để đưa vào log báo lỗi
            String methodName = joinPoint.getSignature().getName();

            // Ném ngoại lệ Runtime để chặt đứt luồng chạy, phương thức gốc sẽ KHÔNG ĐƯỢC CHẠY
            throw new SecurityException(
                    "TRUY CẬP BỊ TỪ CHỐI: User không có quyền gọi phương thức [" + methodName + "]. Yêu cầu quyền ADMIN!"
            );
        }
    }
}