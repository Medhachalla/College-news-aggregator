package com.cbit.aggregator.config;

import com.cbit.aggregator.exception.CustomExceptions;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Rate limiting implementation to prevent brute-force attacks and spam
 */
@Component
public class RateLimitingConfig implements HandlerInterceptor {
    
    private final ConcurrentHashMap<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> lastResetTime = new ConcurrentHashMap<>();
    
    // Rate limits: 100 requests per minute for general endpoints, 5 for auth endpoints
    private static final int GENERAL_RATE_LIMIT = 100;
    private static final int AUTH_RATE_LIMIT = 5;
    private static final long WINDOW_SIZE_MS = 60000; // 1 minute
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String clientIp = getClientIpAddress(request);
        String endpoint = request.getRequestURI();
        
        // Different rate limits for different endpoints
        int rateLimit = endpoint.contains("/api/auth/") ? AUTH_RATE_LIMIT : GENERAL_RATE_LIMIT;
        
        String key = clientIp + ":" + endpoint;
        long currentTime = System.currentTimeMillis();
        
        // Reset counter if window has passed
        if (lastResetTime.getOrDefault(key, 0L) + WINDOW_SIZE_MS < currentTime) {
            requestCounts.put(key, new AtomicInteger(0));
            lastResetTime.put(key, currentTime);
        }
        
        AtomicInteger count = requestCounts.computeIfAbsent(key, k -> new AtomicInteger(0));
        int currentCount = count.incrementAndGet();
        
        if (currentCount > rateLimit) {
            throw new CustomExceptions.RateLimitExceededException(
                "Rate limit exceeded. Maximum " + rateLimit + " requests per minute allowed."
            );
        }
        
        return true;
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
