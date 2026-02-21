package com.shruthi.ratelimiter;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RateLimiterController {

    private final RateLimiterService rateLimiterService;

    public RateLimiterController(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @GetMapping("/request")
public ResponseEntity<ApiResponse> checkRequest(@RequestParam String userId) {

    boolean allowed = rateLimiterService.allowRequest(userId);

    if (allowed) {
        ApiResponse response = new ApiResponse(200, "Request Allowed");
        return new ResponseEntity<>(response, HttpStatus.OK);
    } else {
        ApiResponse response = new ApiResponse(429, "Too Many Requests");
        return new ResponseEntity<>(response, HttpStatus.TOO_MANY_REQUESTS);
    }
}
}