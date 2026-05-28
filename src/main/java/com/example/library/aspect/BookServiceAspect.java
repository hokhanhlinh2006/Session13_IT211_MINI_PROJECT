package com.example.library.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Before("execution(* com.example.library.service.*.*(..))")
    public void beforeMethod(JoinPoint joinPoint) {

        log.info("Method called: {}", joinPoint.getSignature().getName());

        log.info("Arguments: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.example.library.service.*.*(..))",
            returning = "result"
    )
    public void afterReturning(Object result) {

        log.info("Method returned: {}", result);
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.library.service.*.*(..))",
            throwing = "ex"
    )
    public void afterThrowing(Exception ex) {

        log.error("Exception occurred: {}", ex.getMessage());
    }
}