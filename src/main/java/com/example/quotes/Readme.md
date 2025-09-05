# 📖 Quotes API (Spring Boot)

A Spring Boot REST API that returns **random inspirational quotes** with **per-IP rate limiting**.  
Implements all requirements from the assignment, plus Swagger UI for easy testing.

---

## 🚀 Features
- **Random Quote API** → `GET /api/quote`
  - Returns a JSON object:  
    ```json
    { "quote": "The only way to do great work is to love what you do. - Steve Jobs" }
    ```
- **Rate Limiting** → Maximum **5 requests per minute per IP**
  - 6th request within a minute →  
    - **HTTP 429 Too Many Requests**  
    - JSON response:  
      ```json
      { "error": "Rate limit exceeded. Try again in 42 seconds." }
      ```
  - (Best practice: includes `Retry-After` header if enabled)
- **Logging**
  - Every request logs: **Client IP + Response Status**
  - Example log:
    ```
    INFO  Request allowed. IP=127.0.0.1 Status=200
    WARN  Request blocked. IP=127.0.0.1 Status=429 Retry-After=37s
    ```
- **Thread-safe in-memory implementation** → No database needed.
- **Swagger UI** → Interactive API docs at:
  - `http://localhost:8091/swagger-ui.html`  
  - or `http://localhost:8091/swagger-ui/index.html`

---

## ⚙️ Tech Stack
- **Java 17+**
- **Spring Boot 3**
- **Spring Web (REST API)**
- **ConcurrentHashMap + ConcurrentLinkedDeque** (for rate limiting)
- **SLF4J (Logging)**
- **SpringDoc OpenAPI** (Swagger UI)
Access the API

Quotes endpoint:
http://localhost:8091/api/quote

Swagger UI:
http://localhost:8091/swagger-ui.html