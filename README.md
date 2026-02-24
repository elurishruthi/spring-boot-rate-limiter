# Rate Limiter API (Spring Boot)

## Overview
This project implements an in-memory rate limiter using the Sliding Window technique.  
It limits each user to **5 requests per 60 seconds**.

---

## Tech Stack
- Java 17
- Spring Boot
- Embedded Tomcat
- ConcurrentHashMap

---

## Features
- REST API endpoint for rate limiting
- Thread-safe implementation
- Proper HTTP status codes (200, 400, 429)
- JSON structured response

---

## API Endpoint

**GET** `/api/request?userId=yourUserId`

---

## Success Response (200 OK)

```json
{
  "status": 200,
  "message": "Request Allowed",
  "timestamp": "2026-02-21T10:00:00"
}
```

---

## Rate Limit Exceeded (429 Too Many Requests)

```json
{
  "status": 429,
  "message": "Too Many Requests",
  "timestamp": "2026-02-21T10:00:05"
}
```

---

## Possible HTTP Status Codes

- `200 OK` – Request allowed  
- `400 Bad Request` – Missing `userId` parameter  
- `429 Too Many Requests` – Rate limit exceeded  

---

## How It Works

The implementation uses:

- `ConcurrentHashMap<String, Queue<Long>>`
- Sliding Window algorithm
- Timestamp tracking per user
- Automatic cleanup of expired requests

---

## Future Improvements
- Redis-based distributed rate limiter
- Configurable request limits
- Token Bucket implementation
- API key based rate limiting
