package com.re.btth4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.re.btth4.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        log.info("Entering method: {} with arguments: {}",
                joinPoint.getSignature().getName(),
                joinPoint.getArgs());
    }

    @AfterThrowing(pointcut = "execution(* com.re.btth4.service..*(..))", throwing = "ex")
    public void logAfterThrowingService(JoinPoint joinPoint, Exception ex) {
        log.warn("Exception in service method: {} - message: {}",
                joinPoint.getSignature().getName(),
                ex.getMessage());
    }

    @Around("execution(* com.re.btth4.controller..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis() - start;
        log.info("Execution of method {} took {} ms",
                joinPoint.getSignature().getName(),
                elapsed);
        return result;
    }
}
