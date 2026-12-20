# ⚡ Spring Boot Circuit Breaker

A simple implementation of the **Circuit Breaker Design Pattern** using Spring Boot and Resilience4j to build fault-tolerant applications.

### 🛠 Tech Stack

- Java 17
- Spring Boot 3.5.7
- Resilience4j 2.3.0
- Spring AOP
- Maven

### 🚀 Features

- Circuit Breaker using `@CircuitBreaker`
- Custom fallback method
- Failure threshold configuration
- Automatic state transition
- Exception handling

### 🔄 Circuit Breaker States

- 🟢 **CLOSED** – Requests allowed.
- 🔴 **OPEN** – Requests blocked.
- 🟡 **HALF_OPEN** – Test requests allowed.

### ⚙️ Implementation

Using `@CircuitBreaker` annotation with a custom fallback method.

```java
@CircuitBreaker(
    name = "greetService",
    fallbackMethod = "myFallback"
)
@GetMapping("/greet")
public String greet() {
    throw new RuntimeException("Greet Service Failed");
}

public String myFallback(Exception ex) {
    return "Fallback: Service Unavailable";
}
```

### 📝 application.yml

```yaml
spring:
  application:
    name: circuit-breaker-app

server:
  port: 8081

resilience4j:
  circuitbreaker:
    instances:
      greetService:
        registerHealthIndicator: true
        slidingWindowType: COUNT_BASED
        slidingWindowSize: 5
        minimumNumberOfCalls: 5
        failureRateThreshold: 50
        waitDurationInOpenState: 10s
        permittedNumberOfCallsInHalfOpenState: 3
        automaticTransitionFromOpenToHalfOpenEnabled: true
```

### 🔗 API Endpoint

`GET http://localhost:8081/greet`

**Fallback Response:**
```text
Fallback: Service Unavailable
```

### ▶️ Run Project

```bash
mvn clean install
mvn spring-boot:run
```

### 👨‍💻 Author

**Sheikh Abdul Jabbar**

*Building resilient applications with Spring Boot & Microservices.*
