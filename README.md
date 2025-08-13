# Spring Boot Authentication & Authorization with JWT

This project is a **Spring Boot Authentication and Authorization service** implementing **JWT (JSON Web Token)** based security.  
It supports **user registration**, **login**, **role-based access control**, and **secure API access**.

---

## 🚀 Features
- **User Registration** with password encryption using `BCryptPasswordEncoder`
- **JWT-based Authentication** (stateless sessions)
- **Role-based Authorization** (`ROLE_USER`, `ROLE_ADMIN`)
- **Secure APIs** with Spring Security
- **Login Endpoint** returning JWT token
- **Bearer Token Authorization** for protected routes
- **Custom Exception Handling** for security errors

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot 3.x**
- **Spring Security 6**
- **JWT (io.jsonwebtoken JJWT)**
- **Hibernate & JPA**
- **PostgreSQL**
- **Maven**

---

## 📂 Project Structure
src/main/java/com/example/demo
│
├── config # Security configuration and tokenization
├── controller # API endpoints (Register, Login, etc.)
├── entity(model) # Entity classes
├── repository # JPA repositories
└── service # Business logic
