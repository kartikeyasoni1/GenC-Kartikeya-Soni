package com.springlearning.restaurant.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // Pointcut for all service methods
    @Pointcut("execution(* com.springlearning.restaurant.service.*.*(..))")
    public void serviceLayer() {}

    // Pointcut for order operations
    @Pointcut("execution(* com.springlearning.restaurant.service.OrderService.create*(..))")
    public void orderCreation() {}

    @Before("serviceLayer()")
    public void logMethodEntry(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println("🔍 [AOP] Entering: " + className + "." + methodName + "()");
    }

    @After("serviceLayer()")
    public void logMethodExit(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println("✅ [AOP] Exiting: " + className + "." + methodName + "()");
    }

    @Around("orderCreation()")
    public Object logOrderCreation(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        
        System.out.println("🚀 [AOP] Starting order creation...");
        
        try {
            Object result = joinPoint.proceed();
            long endTime = System.currentTimeMillis();
            System.out.println("⏱️ [AOP] Order creation completed in " + (endTime - startTime) + "ms");
            return result;
        } catch (Exception e) {
            System.out.println("❌ [AOP] Order creation failed: " + e.getMessage());
            throw e;
        }
    }

    @AfterReturning(pointcut = "execution(* com.springlearning.restaurant.service.ChefService.prepareOrder(..))", 
                   returning = "result")
    public void logOrderCompletion(JoinPoint joinPoint, Object result) {
        Object[] args = joinPoint.getArgs();
        if (args.length > 0) {
            System.out.println("🎊 [AOP] Order preparation completed successfully!");
        }
    }

    @AfterThrowing(pointcut = "serviceLayer()", throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println("💥 [AOP] Exception in " + className + "." + methodName + "(): " + exception.getMessage());
    }
} 