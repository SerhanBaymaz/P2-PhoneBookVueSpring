# PhoneBook Application

A full-stack phone book management application built with **Vue.js 3** and **Java Spring Boot**.

<summary>📺 Demo Video</summary>

[p2-java.webm](https://github.com/user-attachments/assets/2e352275-74ca-4d94-9bdf-5543f35a8c56)


## 📋 Overview

This application provides a complete solution for managing phone book entries with a modern web interface and RESTful API backend.

### Features

- **Left-side navigation menu** with two main sections:
  - Entity Management
  - Web Service Operations

- **CRUD Operations:**
  - ➕ Add Record (Name, Surname, Age, Email, Phone Number)
  - 🗑️ Delete Record (by Name or Phone Number)
  - 📋 List Records (table format)
  - 🔍 Search Records (by Name or Phone Number)

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    Vue.js 3 Frontend                        │
│              (TypeScript + Vite + Vue Router)               │
└─────────────────────────┬───────────────────────────────────┘
                          │ REST API
                          ▼
┌─────────────────────────────────────────────────────────────┐
│                 Spring Boot 3 Backend                        │
│              (Java 17 + Spring Data JPA)                     │
└─────────────────────────┬───────────────────────────────────┘
                          │ JDBC
                          ▼
┌─────────────────────────────────────────────────────────────┐
│                      PostgreSQL 16                           │
└─────────────────────────────────────────────────────────────┘
```

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| Frontend | Vue.js 3, TypeScript, Vite, Vue Router, Axios |
| Backend | Java 17, Spring Boot 3, Spring Data JPA, Lombok |
| Database | PostgreSQL 16 |
| API Docs | Swagger / OpenAPI |
| Containerization | Docker, Docker Compose, Nginx |

## 🚀 Quick Start

### Using Docker (Recommended)

```bash
# Clone the repository
git clone https://github.com/SerhanBaymaz/P2-PhoneBookVueSpring.git
cd P2-PhoneBookVueSpring

# Start all services
docker-compose up -d --build

# Access the application
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080/api
# Swagger UI: http://localhost:8080/swagger-ui.html
```

### Local Development

#### Prerequisites
- Node.js 20+
- Java 17+
- PostgreSQL 16+ (or use Docker)

#### 1. Start Database
```bash
docker-compose up -d postgres
```

#### 2. Start Backend
```bash
cd backend
./mvnw spring-boot:run
```

#### 3. Start Frontend
```bash
cd frontend
npm install
npm run dev
```

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/entity/add` | Add a new record |
| `GET` | `/api/entity/list` | List all records |
| `GET` | `/api/entity/{id}` | Get record by ID |
| `GET` | `/api/entity/search/{name}` | Search by name |
| `GET` | `/api/entity/search?query=` | Search by name/phone |
| `PUT` | `/api/entity/{id}` | Update a record |
| `DELETE` | `/api/entity/{id}` | Delete by ID |
| `DELETE` | `/api/entity/delete/{name}` | Delete by name |
| `DELETE` | `/api/entity/delete/phone/{phone}` | Delete by phone |

## 📁 Project Structure

```
PhoneBookVueSpring/
├── docker-compose.yml          # Docker orchestration
├── README.md                   # This file
│
├── backend/                    # Spring Boot API
│   ├── src/main/java/com/example/phonebook/
│   │   ├── controller/         # REST controllers
│   │   ├── service/            # Business logic
│   │   ├── repository/         # Data access
│   │   ├── model/              # JPA entities
│   │   ├── dto/                # Data transfer objects
│   │   └── exception/          # Error handling
│   ├── Dockerfile
│   └── pom.xml
│
└── frontend/                   # Vue.js SPA
    ├── src/
    │   ├── components/         # Reusable components
    │   ├── views/              # Page components
    │   ├── api/                # API service
    │   ├── router/             # Vue Router
    │   └── types/              # TypeScript types
    ├── Dockerfile
    └── package.json
```

## 🐳 Docker Services

| Service | Port | Description |
|---------|------|-------------|
| `frontend` | 3000 | Vue.js app served via Nginx |
| `backend` | 8080 | Spring Boot REST API |
| `postgres` | 5432 | PostgreSQL database |

## 📖 Documentation

- [Backend README](./backend/README.md) - API details and configuration
- [Frontend README](./frontend/README.md) - Component structure and setup
- [Swagger UI](http://localhost:8080/swagger-ui.html) - Interactive API docs

## 📄 License

This project is created for educational purposes.
