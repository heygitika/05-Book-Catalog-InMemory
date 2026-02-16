# 05 – Book Catalog (in-memory)

**Difficulty:** ⭐⭐ Medium  
**Focus:** Layered architecture – Controller → Service → Repository (in-memory).

## What you learn

- **Controller**: REST endpoints, delegates to Service.
- **Service**: business logic, delegates to Repository.
- **Repository**: interface + in-memory implementation (no DB yet).
- Using **ResponseEntity** for 200, 201, 404, 204.

## How to run

```bash
mvn spring-boot:run
```

- `GET /api/books` – list all  
- `GET /api/books/{id}` – get one  
- `POST /api/books` – create (body: `{"title":"...", "author":"..."}`)  
- `PUT /api/books/{id}` – update  
- `DELETE /api/books/{id}` – delete  

Data is lost on restart.

## Why this project

Same mental model as a real backend; only the repository implementation will change when we add PostgreSQL.
