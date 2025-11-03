# 🚀 Spring WebFlux Reactive Application - Practical 8

[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 📝 Project Description

This is a **Reactive Application** built using **Spring WebFlux** and **Project Reactor**. It demonstrates the implementation of non-blocking, reactive REST APIs using **Flux** (for multiple items) and **Mono** (for single items).

### ✨ Key Features

- ✅ **Flux Implementation** - Handle stream of 0 to N elements
- ✅ **Mono Implementation** - Handle 0 or 1 element
- ✅ **Reactive REST APIs** - Non-blocking I/O operations
- ✅ **Server-Sent Events (SSE)** - Real-time streaming
- ✅ **Functional Routing** - Alternative to annotation-based approach
- ✅ **Exception Handling** - Global error handling
- ✅ **Complete Test Suite** - Unit and integration tests
- ✅ **Docker Support** - Containerization ready
- ✅ **Actuator Integration** - Health checks and metrics

---

## 🎯 Learning Objectives

This project demonstrates:

1. **Reactive Programming** with Project Reactor
2. **Flux** for handling multiple elements
3. **Mono** for handling single element
4. **Non-blocking I/O** operations
5. **Backpressure** handling
6. **WebFlux functional routing**
7. **Reactive testing** with StepVerifier
8. **Server-Sent Events** implementation

---

## 🛠️ Prerequisites

Before running this application, ensure you have:

- **Java 17** or higher
- **Maven 3.6+** or higher
- **IDE** (IntelliJ IDEA / VSCode / Eclipse) - Optional
- **Docker** - Optional, for containerization
- **Postman** or **cURL** - For API testing

---

## 📁 Project Structure

```
reactive-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/reactivedemo/
│   │   │   ├── ReactiveApplication.java       # Main application
│   │   │   ├── config/
│   │   │   │   ├── RouterConfig.java          # Functional routing
│   │   │   │   └── WebConfig.java             # CORS configuration
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java     # REST endpoints
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ProductNotFoundException.java
│   │   │   ├── handler/
│   │   │   │   └── ProductHandler.java        # Functional handler
│   │   │   ├── model/
│   │   │   │   ├── ApiResponse.java           # Response wrapper
│   │   │   │   └── Product.java               # Product entity
│   │   │   └── service/
│   │   │       └── ProductService.java        # Business logic
│   │   └── resources/
│   │       ├── application.properties         # Configuration
│   │       └── application.yml                # Alternative config
│   └── test/
│       └── java/com/example/reactivedemo/
│           ├── ReactiveApplicationTests.java
│           ├── controller/
│           │   └── ProductControllerTest.java
│           └── service/
│               └── ProductServiceTest.java
├── .gitignore
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/spring-webflux-reactive-demo.git
cd spring-webflux-reactive-demo
```

### 2️⃣ Build the Project

```bash
mvn clean package
```

### 3️⃣ Run the Application

**Option A: Using Maven**

```bash
mvn spring-boot:run
```

**Option B: Using JAR**

```bash
java -jar target/reactive-demo-0.0.1-SNAPSHOT.jar
```

**Option C: Using Docker**

```bash
docker-compose up -d
```

### 4️⃣ Verify the Application

```bash
curl http://localhost:8080/actuator/health
```

Expected response:

```json
{ "status": "UP" }
```

---

## 🌐 API Endpoints

### Base URL

```
http://localhost:8080
```

### Annotation-Based Endpoints

| Method | Endpoint                          | Description           | Response Type |
| ------ | --------------------------------- | --------------------- | ------------- |
| GET    | `/products`                       | Get all products      | Flux<Product> |
| GET    | `/products/{id}`                  | Get product by ID     | Mono<Product> |
| GET    | `/products/stream`                | Stream products (SSE) | Flux<Product> |
| POST   | `/products`                       | Create new product    | Mono<Product> |
| PUT    | `/products/{id}`                  | Update product        | Mono<Product> |
| DELETE | `/products/{id}`                  | Delete product        | Mono<Void>    |
| GET    | `/products/search?name=`          | Search by name        | Flux<Product> |
| GET    | `/products/price-range?min=&max=` | Filter by price       | Flux<Product> |
| GET    | `/products/count`                 | Get count             | Mono<Long>    |

### Functional Endpoints (Alternative)

| Method | Endpoint                | Description       |
| ------ | ----------------------- | ----------------- |
| GET    | `/api/v2/products`      | Get all products  |
| GET    | `/api/v2/products/{id}` | Get product by ID |
| POST   | `/api/v2/products`      | Create product    |
| PUT    | `/api/v2/products/{id}` | Update product    |
| DELETE | `/api/v2/products/{id}` | Delete product    |

---

## 📋 API Examples

### 1. Get All Products (Flux)

```bash
curl http://localhost:8080/products
```

**Response:**

```json
[
  {
    "id": "1",
    "name": "Laptop",
    "description": "High-performance laptop with 16GB RAM",
    "price": 75000.0
  },
  {
    "id": "2",
    "name": "Smartphone",
    "description": "Latest 5G smartphone",
    "price": 45000.0
  }
]
```

### 2. Get Single Product (Mono)

```bash
curl http://localhost:8080/products/1
```

**Response:**

```json
{
  "id": "1",
  "name": "Laptop",
  "description": "High-performance laptop with 16GB RAM",
  "price": 75000.0
}
```

### 3. Stream Products (SSE)

```bash
curl -H "Accept: text/event-stream" http://localhost:8080/products/stream
```

**Response:** (Products streamed one by one)

```
data:{"id":"1","name":"Laptop",...}

data:{"id":"2","name":"Smartphone",...}
```

### 4. Create Product

```bash
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{
    "id": "6",
    "name": "Wireless Mouse",
    "description": "Ergonomic mouse",
    "price": 1500.00
  }'
```

### 5. Search Products

```bash
curl http://localhost:8080/products/search?name=phone
```

### 6. Filter by Price Range

```bash
curl "http://localhost:8080/products/price-range?min=10000&max=50000"
```

---

## 🧪 Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=ProductServiceTest
```

### Generate Test Coverage Report

```bash
mvn jacoco:report
```

---

## 📊 Sample Data

The application comes pre-loaded with 5 products:

| ID  | Name        | Description             | Price (₹) |
| --- | ----------- | ----------------------- | --------- |
| 1   | Laptop      | High-performance laptop | 75,000    |
| 2   | Smartphone  | Latest 5G smartphone    | 45,000    |
| 3   | Tablet      | 10-inch display tablet  | 25,000    |
| 4   | Headphones  | Noise-cancelling        | 8,000     |
| 5   | Smart Watch | Fitness tracker         | 15,000    |

---

## 🔍 Key Concepts

### Flux vs Mono

**Flux:**

- Represents 0 to N elements
- Used for collections/streams
- Example: `Flux<Product> getAllProducts()`

**Mono:**

- Represents 0 or 1 element
- Used for single values
- Example: `Mono<Product> getProductById(String id)`

### Reactive Operators

```java
// Delay elements
Flux.delayElements(Duration.ofSeconds(1))

// Filter
Flux.filter(product -> product.getPrice() > 10000)

// Map/Transform
Mono.map(product -> product.getName())

// Error handling
Mono.onErrorResume(error -> Mono.empty())
```

---

## 🐳 Docker Support

### Build Image

```bash
docker build -t reactive-demo:latest .
```

### Run Container

```bash
docker run -d -p 8080:8080 --name reactive-app reactive-demo:latest
```

### Using Docker Compose

```bash
# Start
docker-compose up -d

# Stop
docker-compose down

# View logs
docker-compose logs -f
```

---

## 📈 Monitoring & Health

### Health Check

```bash
curl http://localhost:8080/actuator/health
```

### Application Info

```bash
curl http://localhost:8080/actuator/info
```

### Metrics

```bash
curl http://localhost:8080/actuator/metrics
```

---

## 🛡️ Error Handling

The application includes global exception handling:

- **404 Not Found** - Product not found
- **400 Bad Request** - Invalid input
- **500 Internal Server Error** - Server errors

**Example Error Response:**

```json
{
  "timestamp": "2024-11-03T10:30:00",
  "status": 404,
  "error": "Product Not Found",
  "message": "Product with ID 999 not found"
}
```

---

## 🎓 Technologies Used

- **Java 17** - Programming language
- **Spring Boot 3.2.0** - Framework
- **Spring WebFlux** - Reactive web framework
- **Project Reactor** - Reactive library
- **Lombok** - Reduce boilerplate
- **JUnit 5** - Testing framework
- **Maven** - Build tool
- **Docker** - Containerization

---

## 📝 Assignment Details

**Practical 8:** Create a basic Reactive Application using Spring WebFlux and Project Reactor. Build REST APIs with endpoints for fetching all products and a single product using Flux and Mono.

### Requirements Met ✅

- [x] Spring WebFlux implementation
- [x] Project Reactor integration
- [x] Flux for multiple products
- [x] Mono for single product
- [x] REST API endpoints
- [x] Complete documentation
- [x] Test cases

---

## 🤝 Contributing

Contributions are welcome! Please see [CONTRIBUTING.md](CONTRIBUTING.md) for details.

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Your Name**

- GitHub: [@your-username](https://github.com/your-username)
- Email: your.email@example.com

---

## 🙏 Acknowledgments

- Spring Team for excellent documentation
- Project Reactor team
- Spring WebFlux community

---

## 📚 References

- [Spring WebFlux Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/web-reactive.html)
- [Project Reactor Guide](https://projectreactor.io/docs/core/release/reference/)
- [Reactive Programming](https://www.reactivemanifesto.org/)

---

**Made with ❤️ for Practical 8**

_Last Updated: November 3, 2024_
