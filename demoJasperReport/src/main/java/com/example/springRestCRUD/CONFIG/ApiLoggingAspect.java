package com.example.springRestCRUD.CONFIG;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class ApiLoggingAspect {

    // PointCut (match all methods inside ProductService)
    @Pointcut("execution(* com.example.springRestCRUD.service.ProductService.*(..))")
    public  void productMethods(){}


    // Match only your Rest Controllers
    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public  void restControllerMethods(){}

    // Before Advice
    @Before("productMethods()")
    public void beforeAdvice(JoinPoint joinPoint){
        System.out.println("Before Methods: "+ joinPoint.getSignature());
    }

    @After("productMethods()")
    public void afterAdvice(JoinPoint joinPoint){
        System.out.println("After Methods: "+ joinPoint.getSignature());
    }

//    @Around("restControllerMethods()")
//    public Object longRestApi(ProceedingJoinPoint pjp) throws Throwable {
//        long start = System.currentTimeMillis();
//
//        MethodSignature methodSignature =(MethodSignature) pjp.getSignature();
//
//        String className = methodSignature.getDeclaringType().getSimpleName();
//        String methodName = methodSignature.getName();
//        Object[] args = pjp.getArgs();
//
//        System.out.println("════════════════════════════════════");
//        System.out.println("▶ API CALL");
//        System.out.println("Controller : " + className);
//        System.out.println("Method     : " + methodName);
//        System.out.println("Arguments  : " + Arrays.toString(args));
//
//        // Execute actual controller method
//        Object response = pjp.proceed();
//
//        long duration = System.currentTimeMillis() - start;
//
//        System.out.println("◀ API RESPONSE");
//        System.out.println("Returned   : " + response);
//        System.out.println("⏱ Time     : " + duration + " ms");
//        System.out.println("════════════════════════════════════\n");
//
//        return response;
//    }
}
