package com.sanctusdei.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class RecordTimeAspect {

    @Around("execution(* com.sanctusdei.service.impl.*.*(..))")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        long begin = System.currentTimeMillis();

        try {

            return pjp.proceed();

        } finally {

            long end = System.currentTimeMillis();

            log.info("{} 执行耗时: {}ms",

                    pjp.getSignature().toShortString(),

                    end - begin);

        }
    }
}