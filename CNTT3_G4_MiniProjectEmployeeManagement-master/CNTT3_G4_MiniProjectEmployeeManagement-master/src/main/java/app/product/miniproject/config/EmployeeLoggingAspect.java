package app.product.miniproject.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * AOP Aspect for logging and performance monitoring
 */
@Component
@Aspect
public class EmployeeLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeLoggingAspect.class);

    /**
     * @Before advice - Log method name before execution on controller methods
     */
    @Before("execution(* app.product.miniproject.controller.*.*(..))")
    public void beforeControllerMethod(org.aspectj.lang.JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("Executing controller method: {}", methodName);
    }

    /**
     * @AfterReturning advice - Log result after service method execution
     */
    @AfterReturning(pointcut = "execution(* app.product.miniproject.service.*.*(..))", returning = "result")
    public void afterReturningServiceMethod(org.aspectj.lang.JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("Service method {} returned: {}", methodName, result != null ? result.toString() : "null");
    }

    /**
     * @Around advice - Measure execution time of controller methods
     */
    @Around("execution(* app.product.miniproject.controller.*.*(..))")
    public Object aroundControllerMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();

        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();

        long executionTime = endTime - startTime;
        logger.info("Controller method {} executed in {} milliseconds", methodName, executionTime);

        return result;
    }
}

