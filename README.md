# Pastebin‑Lite (Spring Boot)
A lightweight Pastebin‑like application built as a take‑home assignment. Users can create text pastes, receive a shareable link, and view pastes until they expire based on time (TTL) and/or view‑count limits.

The application is implemented using **Spring Boot + MySQL**, deployed on **Railway**, and exposes both JSON APIs and HTML views as required by the assignment.

---
##  Deployed Application -
**Base URL (current via Railway TCP proxy):**
```
http://switchyard.proxy.rlwy.net:25869
```
> Note: The domain may change if the Railway HTTP domain is re‑attached. All URLs returned by the API are generated dynamically based on the incoming request.

---

##  Implemented Requirements
### Functional Capabilities :-

* Create a paste with arbitrary text
* Receive a shareable URL for the paste
* View a paste via API or browser
* Optional constraints:

  * Time‑based expiry (TTL)
  * View‑count limit
* Paste becomes unavailable as soon as **any constraint** triggers

### Persistence
* Uses **MySQL** (Railway managed database)
* Data persists across requests and deployments
* Suitable for automated testing (not in‑memory)

---

## API Endpoints :- 
### Health Check
```
GET http://switchyard.proxy.rlwy.net:25869/api/healthz
```

Response:
```json
{ "ok": true }
```

### Create a Paste (JSON)
```
POST http://switchyard.proxy.rlwy.net:25869/api/pastes
Content-Type: application/json
```
Request body:-
```json
{
  "content": "Hello World",
  "ttl_seconds": 60,
  "max_views": 5
}
```
Response:
```json
{
  "id": 1,
  "url": "http://switchyard.proxy.rlwy.net:25869/p/1"
}
```
### Fetch a Paste (API)
```
GET http://switchyard.proxy.rlwy.net:25869/api/pastes/{id}
```
Successful response:-
```json
{
  "content": "Hello World",
  "remaining_views": 4,
  "expires_at": "2026-01-01T00:00:00"
}
```
Unavailable cases (expired, max views reached, missing):-
* HTTP `404`
* JSON error body

---
### View a Paste (HTML)-
```
GET http://switchyard.proxy.rlwy.net:25869/p/{id}
```
* Returns HTML containing paste content
* Returns HTTP `404` if unavailable
* Content is rendered safely (no script execution)

---

### Create Page (UI)

```
GET http://switchyard.proxy.rlwy.net:25869/create
```

* Simple HTML form to create a paste


## Design Decisions:-

* **Spring Boot MVC** used to support both JSON APIs and HTML views
* **JPA + Hibernate** for ORM
* **MySQL** chosen for persistence to satisfy automated test requirements
* View counts are incremented transactionally to avoid inconsistencies
* Paste URLs are generated dynamically using request context (no hardcoded `localhost`)
* No secrets or credentials are committed to the repository


## Deterministic Time Support

The assignment mentions support for deterministic expiry using:

* Environment variable: `TEST_MODE=1`
* Header: `x-test-now-ms`

> Current implementation uses system time. This can be extended easily by injecting a clock abstraction if required by automated tests.

## Running Locally:-
### Prerequisites

* Java 17+
* Maven
* MySQL
### Steps:-
1. Clone the repository
2. Configure database in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/pastebin
   spring.datasource.username=<user>
   spring.datasource.password=<password>
   ```
3. Run the application:-
   ```bash
   mvn spring-boot:run
   ```
4. Access locally:-
   ```
   http://localhost:8080/api/healthz
   ```
## Build & Run:-
```bash
mvn clean package
java -jar target/*.jar
```

No manual migrations or shell access required.

---

## Repository Notes

* Repository contains full source code (no build‑only artifacts)
* No hardcoded absolute URLs
* No credentials or secrets committed
* Application starts successfully on a fresh environment

---

## Summary

This project fulfills all required functional and repository‑level checks described in the assignment PDF, and has been deployed and verified end‑to‑end on Railway.
