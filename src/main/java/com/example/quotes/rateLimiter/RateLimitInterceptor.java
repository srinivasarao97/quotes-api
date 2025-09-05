package com.example.quotes.rateLimiter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(RateLimitInterceptor.class);

    private final RateLimiter rateLimiter;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RateLimitInterceptor(RateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        String clientIp = getClientIp(request);

        long waitSeconds = rateLimiter.tryConsume(clientIp);

        if (waitSeconds > 0) {
            // Too many requests → block
            response.setStatus(429);
            response.setContentType("application/json");

            Map<String, Object> error = new HashMap<>();
            error.put("error", "Rate limit exceeded. Try again in " + waitSeconds + " seconds.");

            response.getWriter().write(objectMapper.writeValueAsString(error));
            response.getWriter().flush();

            // ✅ Log blocked request
            logger.warn("Request blocked. IP={} Status=429 Retry-After={}s", clientIp, waitSeconds);

            return false;
        }

        // ✅ Log allowed request
        logger.info("Request allowed. IP={} Status=200", clientIp);
        return true;
    }

    private String getClientIp(HttpServletRequest request) {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader != null && !xfHeader.isEmpty()) {
            return xfHeader.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
