package re.bt3.aspect;



import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around(
            "execution(* re.bt3.service.impl.InventoryServiceImpl.*(..))"
    )
    public Object measurePerformance(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long executionTime =
                    System.currentTimeMillis() - start;

            String methodName =
                    joinPoint.getSignature().getName();

            log.info(
                    "Hàm {} chạy mất {} ms",
                    methodName,
                    executionTime
            );

            if (executionTime > 500) {

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        methodName,
                        executionTime
                );
            }

            return result;

        } catch (IllegalArgumentException e) {

            log.warn(
                    "Lỗi nghiệp vụ tại {}: {}",
                    joinPoint.getSignature().getName(),
                    e.getMessage()
            );

            throw e;

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống tại {}",
                    joinPoint.getSignature().getName(),
                    e
            );

            throw e;
        }
    }
}
