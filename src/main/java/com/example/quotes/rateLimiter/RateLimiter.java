package com.example.quotes.rateLimiter;

import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

import org.springframework.stereotype.Component;

@Component
public class RateLimiter {

    private static final int MAX_REQUESTS = 5;
    private static final long TIME_WINDOW_MS = 60 * 1000; 

    
    private final Map<String, Deque<Long>> requestLogs = new ConcurrentHashMap<>();

    public long tryConsume(String clientIp) {
        long now = System.currentTimeMillis();

        
        requestLogs.putIfAbsent(clientIp, new ConcurrentLinkedDeque<>());
        Deque<Long> timestamps = requestLogs.get(clientIp);

        synchronized (timestamps) {
            
            while (!timestamps.isEmpty() && (now - timestamps.peekFirst()) > TIME_WINDOW_MS) {
                timestamps.pollFirst();
            }

            if (timestamps.size() < MAX_REQUESTS) {
                
                timestamps.addLast(now);
                return 0;
            } else {
                
                long oldest = timestamps.peekFirst();
                long waitMs = TIME_WINDOW_MS - (now - oldest);
                return (waitMs / 1000) + 1; 
            }
        }
    }
}

