package project.bai1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // BEFORE - controller
    @Before("execution(* project.bai1.controller.*.*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {

        log.info("Method called: {}",
                joinPoint.getSignature().getName());

        log.info("Arguments: {}",
                Arrays.toString(joinPoint.getArgs()));
    }

    // AFTER RETURNING - service
    @AfterReturning(
            pointcut = "execution(* project.bai1.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(
            org.aspectj.lang.JoinPoint joinPoint,
            Object result) {

        log.info("Method {} returned: {}",
                joinPoint.getSignature().getName(),
                result);
    }

    // AROUND - controller
    @Around("execution(* project.bai1.controller.*.*(..))")
    public Object measureTime(
            ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("{} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start));

        return result;
    }
}