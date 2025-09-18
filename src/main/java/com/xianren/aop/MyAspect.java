package com.xianren.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;

@Aspect
@Order(1)
public class MyAspect {

    @Pointcut("execution(* com.xianren.service.impl.DeptServiceImpl.*(..))")

    @Around("execution(* com.xianren.service.impl.DeptServiceImpl.*(..))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("around");
        pjp.proceed();
        Object o = new Object();
        return o;
    }
}
