# LibraryHub — Library Management System

A full-stack library management system built with **Java 17**, **Spring Boot 3**, **MySQL**, and **JWT authentication**.

## Features

- Book catalogue management (CRUD, search, filter by genre/availability)
- Member management (CRUD, status tracking)
- Book borrowing and return system
- Automatic fine calculation for overdue books (Rs 2/day)
- Dashboard with stats and most-borrowed books
- JWT-based authentication (ADMIN / LIBRARIAN roles)

## Getting Started

### 1. Create database
```sql
CREATE DATABASE libraryhub;
```

### 2. Update credentials
Edit `src/main/resources/application.properties`

### 3. Run
```bash
mvn spring-boot:run
```
API runs on `http://localhost:8083`

### 4. Open frontend
Open `frontend/index.html` in browser.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register |
| POST | `/api/auth/login` | Login |
| GET/POST | `/api/books` | List / Add books |
| PUT/DELETE | `/api/books/{id}` | Update / Delete book |
| GET/POST | `/api/members` | List / Add members |
| PUT/DELETE | `/api/members/{id}` | Update / Delete member |
| POST | `/api/borrows` | Issue book |
| PATCH | `/api/borrows/{id}/return` | Return book |
| GET | `/api/borrows` | List all borrow records |
| GET | `/api/dashboard` | Dashboard stats |
