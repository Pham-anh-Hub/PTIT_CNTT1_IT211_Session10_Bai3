package session10_bai3.ptit_cntt1_it211_session10_bai3.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* session10_bai3.ptit_cntt1_it211_session10_bai3.service.InventoryService.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            String methodName = joinPoint.getSignature().getName();

            // INFO
            log.info("Hàm {} chạy mất {} ms", methodName, executionTime);
            // WARN nếu > 500ms
            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }

            return result;

        } catch (IllegalArgumentException ex) {

            // WARN lỗi nghiệp vụ
            log.warn("Business warning in {}: {}", joinPoint.getSignature().getName(), ex.getMessage());
            throw ex;

        } catch (DataAccessException ex) {
            // ERROR lỗi DB
            log.error("Database error in {}", joinPoint.getSignature().getName(), ex);
            throw ex;
        }
    }
}