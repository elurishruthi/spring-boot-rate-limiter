package com.shruthi.ratelimiter;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {

    private final int maxRequests = 5;
    private final long timeWindowMillis = 60000;

    // Stores request timestamps per user (thread-safe map for concurrent access)
    private final Map<String, Queue<Long>> userRequests = new ConcurrentHashMap<>();

    public boolean allowRequest(String userId) {

        long currentTime = System.currentTimeMillis();

        userRequests.putIfAbsent(userId, new LinkedList<>());
        Queue<Long> requests = userRequests.get(userId);

        while (!requests.isEmpty() &&
               currentTime - requests.peek() > timeWindowMillis) {
            requests.poll();
        }

        if (requests.size() < maxRequests) {
            requests.add(currentTime);
            return true;
        }

        return false;
    }
}