# 🧪 SSE PoC – Spring Boot (Java 21) + React (Node 22)

This project is a **proof of concept (PoC)** demonstrating how to use **Server-Sent Events (SSE)** to stream real-time data from a Spring Boot backend to a React frontend.

It includes:
- A backend built with **Spring Boot (WebFlux)** and **MariaDB**
- A frontend built with **React + Vite**
- Real-time synchronization of a list of users using **SSE**

## 🚀 Getting Started

### 📦 Requirements

- Java 21
- Node.js 22
- MariaDB (or MySQL-compatible database)

### 🛠️ Database Setup

Create a database named `db_poc_sse`:

```sql
CREATE DATABASE db_poc_sse CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 🔁 Run the Backend

```bash
cd back
mvn spring-boot:run
```

Default API base URL:  
📍 `http://localhost:8080`

### 🌐 Run the Frontend

```bash
cd front
npm install
npm run dev
```

Default frontend URL:  
📍 `http://localhost:5173`

## 🧠 How It Works

- On load, the React app fetches the full user list via `GET /users`
- Then it opens a live SSE connection to `GET /users/sse`
- Whenever a user is created or updated:
  - The backend saves the data to the database
  - It pushes a `user-updated` event to all connected clients via SSE
- The frontend updates the display in real time

## 📡 Available API Endpoints

| Method | Endpoint            | Description                        |
|--------|---------------------|------------------------------------|
| `GET`  | `/users`            | Retrieve all users                 |
| `GET`  | `/users/sse`        | Stream user updates via SSE        |
| `POST` | `/users`            | Create a new user                  |
| `PUT`  | `/users/{id}`       | Update an existing user            |

## 🔐 CORS Support

The backend uses `@CrossOrigin` to allow requests from the frontend (`http://localhost:5173` by default).

## ⚙️ Example `application.yml`

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mariadb://localhost:3306/db_poc_sse
    username: root
    password: root
    driver-class-name: org.mariadb.jdbc.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
```

## 🧪 Test Requests

### ➕ Create a User

```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Alice", "lastName": "Durand", "email": "alice@demo.com"}'
```

### ✏️ Update a User

```bash
curl -X PUT http://localhost:8080/users/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Alice", "lastName": "Martin", "email": "alice@demo.com"}'
```

## 📜 License

This project is licensed under the [MIT License](./LICENSE).  
Feel free to use, modify, and distribute it as you wish.