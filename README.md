# Simple Hello World API

A simple Java-based HTTP API built with Spring Boot that returns a greeting message based on the first letter of a given name.

---

## Tech Stack

- Java 17
- Spring Boot 3.5.6
- Maven
- Springdoc OpenAPI (Swagger UI)
- JUnit 5 + Mockito

---

## How to Run the Application

### Prerequisites
- Java 17 or later
- Maven 3.6 or later

### Steps

1. Clone the repository
```bash
   git clone https://github.com/SachinthaDilshan96/simple-api.git
   cd simple-api
```

2. Checkout the develop branch
```bash
   git checkout develop
```

3. Run the application
```bash
   mvn spring-boot:run
```

The application will start on `http://localhost:8080`

---

## API Usage

### Endpoint
GET /api/v1/simple-api/hello-world?name={name}

### Examples

**Valid name (A–M):**
```bash
curl "http://localhost:8080/api/v1/simple-api/hello-world?name=alice"
```
```json
{
  "message": "Hello Alice"
}
```

**Invalid name (N–Z):**
```bash
curl "http://localhost:8080/api/v1/simple-api/hello-world?name=nancy"
```
```json
{
  "timestamp": "2024-01-15T10:30:00.000Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid Input",
  "path": "/api/v1/simple-api/hello-world"
}
```

---

## Swagger UI

Once the application is running, visit:
http://localhost:8080/swagger-ui/index.html#/ 

## How to Run the Tests

```bash
mvn test
```

### Test Coverage

| Test Class | What It Tests                                                         |
|---|-----------------------------------------------------------------------|
| `SayHelloServiceImplTest` | Tests related to Business logic and validation logic                  |
| `SayHelloControllerTest` | Tests related to Controller layer status codes and response structure |

## Assumptions

- Names whose first letter is digits, special characters, symbols are treated as invalid and return `400 Bad Request`
- Whitespace-only names are treated as missing and return `400 Bad Request`
- Names are trimmed before processing - leading and trailing spaces are ignored (those spaces were assumed as typing mistakes)
- The response name is always title-cased regardless of input casing — `"ALICE"`, `"alice"`, `"aLiCe"` all return `"Hello Alice"`
- The boundary letters `M` (last of A–M) and `N` (first of N–Z) are treated strictly (N excluded) `M` returns 200, `N` returns 400


