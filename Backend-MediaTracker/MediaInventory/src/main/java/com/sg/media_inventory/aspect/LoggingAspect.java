package com.sg.media_inventory.aspect;

import lombok.extern.log4j.Log4j2;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Log4j2
public class LoggingAspect {

    @Around("execution(* com.sg.media_inventory.service..*(..))")
    public Object logServiceMethods(ProceedingJoinPoint pjp) throws Throwable {
        String method = pjp.getSignature().toShortString();
        log.info("Entering {}", method);
        try {
            Object result = pjp.proceed();
            log.info("Exiting {} - success", method);
            return result;
        } catch (Throwable t) {
            log.error("Exiting {} - exception: {}", method, t.getMessage(), t);
            throw t;
        }
    }
}
