package com.example.ansari.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class LoggingAspect {
	public static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
	
   @Around("execution(* com.example.ansari.controller.ProductContorller.*(..)) || " +
           "execution(* com.example.ansari.service.ProductService.*(..))")
public Object logMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
       // Get method signature (e.g., "getProducts()")
       String methodName = joinPoint.getSignature().toShortString();
       logger.error("ANSARI -- Entering method: {}", methodName);
       // Measure start time
       long startTime = System.nanoTime();
       try {
           // Proceed with the method execution
           Object result = joinPoint.proceed();
           long endTime = System.nanoTime();
           long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
           logger.info("ANSARI -- Exiting method: {}. Execution time: {} ms", methodName, duration);
           return result;
       } catch (Throwable throwable) {
           // Log any exceptions
        logger.error("Exception in method: {}. Error: {}", methodName, throwable.getMessage());
           throw throwable;
       }
   }
}



