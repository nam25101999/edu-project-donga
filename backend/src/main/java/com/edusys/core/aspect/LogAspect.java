package com.edusys.core.aspect;

import com.edusys.core.annotation.Loggable;
import com.edusys.modules.system.service.SystemLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class LogAspect {

    private final SystemLogService systemLogService;
    private final ObjectMapper objectMapper;

    @Pointcut("@annotation(com.edusys.core.annotation.Loggable)")
    public void loggableMethods() {}

    @AfterReturning(pointcut = "loggableMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            Loggable loggable = method.getAnnotation(Loggable.class);

            if (loggable == null) return;

            String action = loggable.action();
            String entity = loggable.entity();
            String description = loggable.value();
            
            // Extract IP
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
            String clientIp = request.getRemoteAddr();

            // Extract payload (new value) from arguments if it's a CREATE or UPDATE
            String newValue = "";
            Object[] args = joinPoint.getArgs();
            if (args.length > 0) {
                // Usually the first argument is the Request DTO
                newValue = objectMapper.writeValueAsString(args[0]);
            }

            // Extract ID from result if available (for CREATE) or from arguments (for UPDATE/DELETE)
            String entityId = "";
            if (args.length > 0 && args[0] instanceof java.util.UUID) {
                entityId = args[0].toString();
            }

            systemLogService.logAction(
                    action,
                    entity,
                    entityId,
                    null,
                    newValue,
                    clientIp,
                    description
            );

        } catch (Exception e) {
            log.error("Error in LogAspect: ", e);
        }
    }
}
