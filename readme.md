# 🏦 Banking System Backend

A secure banking backend built with **Spring Boot**, featuring JWT
authentication, role-based access control (RBAC), transaction
management, fraud detection, and OpenAPI (Swagger) documentation.

------------------------------------------------------------------------

## 🚀 Features

-   🔐 JWT-based Authentication
-   👥 Role-Based Access Control (CUSTOMER / ADMIN)
-   🏦 Account Management
-   💸 Secure Fund Transfers
-   📜 Transaction History
-   🚨 Rule-Based Fraud Detection
-   📖 OpenAPI (Swagger UI)
-   🌐 CORS Configuration
-   🛡 Stateless Security (Spring Security 6)

------------------------------------------------------------------------

## 🛠 Tech Stack

-   Java 17+
-   Spring Boot 3+
-   Spring Security (JWT)
-   Spring Data JPA (Hibernate)
-   MySQL / PostgreSQL
-   Maven
-   Springdoc OpenAPI

------------------------------------------------------------------------

## 📂 Project Structure

src/main/java/com/example/banking

-   config/ → Security & OpenAPI configuration
-   controller/ → REST controllers
-   service/ → Business logic
-   repository/ → JPA repositories
-   entity/ → JPA entities
-   dto/ → Request & Response DTOs
-   exception/ → Global exception handling
-   security/ → JWT filter & authentication logic

------------------------------------------------------------------------

## 🔐 Authentication & Authorization

-   Users register and login using email & password.

-   JWT token issued upon successful authentication.

-   Protected endpoints require:

    Authorization: Bearer `<token>`

-   Roles supported:

    -   CUSTOMER
    -   ADMIN

------------------------------------------------------------------------

## 💸 Transfer Flow

1.  User authenticated via JWT\
2.  Source account derived from authentication\
3.  Validation checks (account status, balance, etc.)\
4.  Fraud detection rules executed\
5.  Funds transferred atomically (@Transactional)\
6.  Transaction saved in database

------------------------------------------------------------------------


## 📖 API Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

 
------------------------------------------------------------------------

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

git clone https://github.com/yourusername/banking-backend.git cd
banking-backend

### 2️⃣ Configure Database

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

### 3️⃣ Run Application

mvn clean install mvn spring-boot:run

Application runs at:

http://localhost:8080

------------------------------------------------------------------------

## 🔑 Example Endpoints

POST /v1/api/auth/register\
POST /v1/api/auth/login\
POST /v1/api/accounts/transfer\
POST /v1/api/accounts/deposit\
GET /v1/api/transactions

------------------------------------------------------------------------

## 🛡 Security Notes

-   Stateless session management
-   CSRF disabled (JWT-based API)
-   BCrypt password hashing
-   Swagger endpoints publicly accessible
-   JWT filter excludes documentation paths

------------------------------------------------------------------------

## 📌 Future Improvements

-   Two-Factor Authentication (2FA)\
-   Machine Learning Fraud Detection\
-   Docker Containerization\
-   CI/CD Pipeline\
-   Rate Limiting\
-   Audit Logging

------------------------------------------------------------------------

## 👨‍💻 Author

Ademola Samuel\
Backend Developer
