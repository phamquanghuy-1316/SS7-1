package com.bt1;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {

    @Around("execution(* com.bank.digital.transaction.service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed(); // gọi phương thức gốc

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("LOG: " + joinPoint.getSignature().toShortString() +
                " chạy trong " + duration + "ms");

        return result;
    }
}
