# Finance API

Spring Boot 3.x REST API for finance record management with JWT authentication and role-based access control.

## Tech Stack

- Java 21
- Spring Boot 3.5.13 (Web, JPA, Security, Validation)
- PostgreSQL + Flyway
- JWT (jjwt 0.11.5)
- Lombok
- Maven

## Quick Start

1. Clone repository
2. Copy `.env.example` to `.env` (if exists) or create `.env`:
   ```
   DB_NAME=finance_db
   DB_USER=postgres
   DB_PASSWORD=password
   DB_PORT=5433
   DB_URL=jdbc:postgresql://localhost:5433/finance_db
   JWT_SECRET=your_secret_key_here_which_is_at_least_32_characters_long
   JWT_EXPIRATION=3600
   ```

3. Start PostgreSQL:
   ```bash
   docker-compose up -d
   ```

4. Run application:
   ```bash
   mvn spring-boot:run
   ```

5. API available at http://localhost:8080

## Seed Users

| Email | Password | Role |
|-------|----------|------|
| admin@finance.com | password123 | ADMIN |
| analyst@finance.com | password123 | ANALYST |
| viewer@finance.com | password123 | VIEWER |

## API Endpoints

### Auth
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login

### Users (ADMIN only)
- `GET /api/users` - List users
- `GET /api/users/{id}` - Get user by ID
- `PATCH /api/users/{id}/role` - Update user role
- `PATCH /api/users/{id}/status` - Update user status

### Records
- `GET /api/records` - List records (with filters)
- `GET /api/records/{id}` - Get record by ID
- `POST /api/records` - Create record (ADMIN only)
- `PUT /api/records/{id}` - Update record (ADMIN only)
- `DELETE /api/records/{id}` - Soft delete (ADMIN only)

**Filters:**
- `?type=INCOME` or `?type=EXPENSE`
- `?category=Salary`
- `?startDate=2024-01-01&endDate=2024-12-31`
- `?page=0&size=10`

### Dashboard
- `GET /api/dashboard/summary` - Summary (all roles)
- `GET /api/dashboard/trends` - Monthly trends (ADMIN/ANALYST)
- `GET /api/dashboard/categories` - Categories (ADMIN/ANALYST)

## Roles

**VIEWER:** Read records, view summary
**ANALYST:** All VIEWER + view trends/categories
**ADMIN:** Full CRUD access, user management

## Build

```bash
mvn clean install
mvn spring-boot:run
```

## License
MIT
