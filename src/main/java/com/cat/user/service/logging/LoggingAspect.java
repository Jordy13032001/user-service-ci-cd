package com.cat.user.service.logging;

import java.util.Arrays;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

	private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

	@Around("within(com.cat.user.service.controller..*) || within(com.cat.user.service.service..*)")
	public Object logApplicationBoundary(ProceedingJoinPoint joinPoint) throws Throwable {
		long startedAt = System.currentTimeMillis();
		String methodName = joinPoint.getSignature().toShortString();
		LOGGER.info("Starting {} args={}", methodName, Arrays.toString(joinPoint.getArgs()));
		try {
			Object result = joinPoint.proceed();
			LOGGER.info("Completed {} durationMs={}", methodName, System.currentTimeMillis() - startedAt);
			return result;
		} catch (Throwable exception) {
			LOGGER.error("Failed {} durationMs={} error={}",
					methodName,
					System.currentTimeMillis() - startedAt,
					exception.getMessage());
			throw exception;
		}
	}
}
