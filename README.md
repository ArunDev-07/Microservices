# Employee Management System — Microservices Architecture

A Spring Boot microservices project demonstrating service discovery, centralized API routing, inter-service communication, and fault tolerance — built as a hands-on exploration of microservices fundamentals.

## 🏗️ Architecture

```
                          ┌─────────────────────┐
                          │   API Gateway        │  :8080
                          │  (Spring Cloud GW)   │
                          └──────────┬───────────┘
                                     │
                  ┌──────────────────┼──────────────────┐
                  │                                      │
        ┌─────────▼──────────┐               ┌──────────▼──────────┐
        │  employee-service   │  Feign Client │  department-service  │
        │       :8081          │──────────────▶│        :9090          │
        └─────────┬──────────┘               └──────────┬──────────┘
                  │                                      │
                  └──────────────┬───────────────────────┘
                                 │
                       ┌─────────▼──────────┐
                       │  service-registry   │  :8761
                       │      (Eureka)        │
                       └──────────────────────┘

                       ┌──────────────────────┐
                       │       MySQL           │  :3306
                       └──────────────────────┘
```

All services register with Eureka on startup. The API Gateway routes incoming requests by service ID, and `employee-service` calls `department-service` directly via a Feign client wrapped in a Resilience4j circuit breaker.

## ✨ Key Features

- **Service Discovery** — all services register with and are discovered through Netflix Eureka
- **API Gateway** — single entry point routing requests to the correct downstream service
- **Inter-service Communication** — Feign client for declarative REST calls between services
- **Fault Tolerance** — Resilience4j circuit breaker with a graceful fallback when `department-service` is unavailable
- **Client-side Load Balancing** — Spring Cloud LoadBalancer distributes requests across registered instances
- **Containerized** — Docker Compose setup for MySQL + all services
- **Notification Trigger** — REST-based notification flow on employee/department changes

## 🛠️ Tech Stack

| Category            | Technology                              |
|----------------------|------------------------------------------|
| Language             | Java 17                                  |
| Framework            | Spring Boot, Spring Cloud                |
| Service Discovery    | Netflix Eureka                           |
| API Gateway          | Spring Cloud Gateway                     |
| Inter-service Comms  | OpenFeign                                |
| Resilience           | Resilience4j (Circuit Breaker)           |
| Load Balancing       | Spring Cloud LoadBalancer                |
| Database             | MySQL 8.4                                |
| Containerization     | Docker, Docker Compose                   |
| Build Tool           | Maven                                    |

## 📂 Project Structure

```
.
├── service-registry/        # Eureka discovery server (8761)
├── api-gateway/              # Spring Cloud Gateway (8080)
├── department-service/       # Department CRUD service (9090)
├── employee-service/         # Employee CRUD + Feign client to department-service (8081)
├── notification-service/     # REST-based notification trigger
└── docker-compose.yml
```

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.x (or use the bundled Docker container)
- Docker & Docker Compose (optional, for containerized run)

### Option A — Run with Docker Compose

```bash
docker compose up --build
```

This spins up MySQL, service-registry, department-service, employee-service, and api-gateway.

### Option B — Run manually

Start each service in order:

```bash
# 1. Start the discovery server
cd service-registry && mvn spring-boot:run

# 2. Start department-service
cd department-service && mvn spring-boot:run

# 3. Start employee-service
cd employee-service && mvn spring-boot:run

# 4. Start the API gateway
cd api-gateway && mvn spring-boot:run
```

Eureka dashboard: [http://localhost:8761](http://localhost:8761)

## 📡 Sample API Endpoints

> Routed through the gateway at `http://localhost:8080`, or called directly on each service's port.

| Method | Endpoint                                  | Description                                      |
|--------|--------------------------------------------|---------------------------------------------------|
| GET    | `/api/employees/{id}`                      | Fetch an employee by ID                           |
| GET    | `/api/employees/{id}/with-department`      | Fetch employee with department details (Feign + circuit breaker) |
| POST   | `/api/employees`                           | Create a new employee                             |
| GET    | `/api/departments/{id}`                    | Fetch a department by ID                          |

*(Adjust these to match your actual controller mappings.)*

## 🧩 Resilience Pattern

`employee-service` calls `department-service` through a Feign client wrapped with a Resilience4j circuit breaker:

```java
@CircuitBreaker(name = "departmentService", fallbackMethod = "departmentFallback")
public EmployeeResponse getEmployeeWithDepartment(Long id) { ... }
```

If `department-service` is down or the failure rate crosses the configured threshold, the circuit opens and the fallback method returns a degraded response (`"Department Service Unavailable"`) instead of failing the whole request.

## 🔭 Roadmap

- [ ] Async, event-driven notifications via Kafka
- [ ] Centralized configuration with Spring Cloud Config
- [ ] Distributed tracing (Micrometer Tracing / Zipkin)
- [ ] Containerize notification-service
- [ ] CI/CD pipeline (GitHub Actions)

## 👤 Author

**Arun G**
[GitHub](https://github.com/Arun-G) · [LeetCode](https://leetcode.com/ArunDev-07)

## 📄 License

This project is for educational purposes as part of placement preparation.
