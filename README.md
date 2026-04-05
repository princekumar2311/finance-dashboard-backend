# finance-dashboard-backend
Backend system for managing financial records with role-based access control, built using Spring Boot, JPA, and MySQL. Includes APIs for CRUD operations and dashboard summary analytics.
# 📘 Finance Data Processing and Access Control Backend

## 📌 Overview

This project is a backend system designed to manage financial records and enforce role-based access control. It provides APIs for handling financial data and generating summary insights for a dashboard.

---

## ⚙️ Setup Instructions

1. Clone the repository
2. Open the project in IntelliJ / Eclipse
3. Configure MySQL in `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

4. Run the application
5. Application will start on:

```
http://localhost:9090
```

---

## 🔐 Authentication

* Basic Authentication is used
* Credentials:

```
Username: admin
Password: 1234
```

---

## 🔗 API Endpoints

### 👤 User APIs

| Method | Endpoint | Description   |
| ------ | -------- | ------------- |
| POST   | /users   | Create user   |
| GET    | /users   | Get all users |

---

### 💰 Record APIs

| Method | Endpoint      | Description     |
| ------ | ------------- | --------------- |
| POST   | /records      | Create record   |
| GET    | /records      | Get all records |
| DELETE | /records/{id} | Delete record   |

---

### 📊 Dashboard API

| Method | Endpoint           | Description                  |
| ------ | ------------------ | ---------------------------- |
| GET    | /dashboard/summary | Get income, expense, balance |

---

## 📊 Business Logic

* Total Income → Sum of all records with type = "income"
* Total Expense → Sum of all records with type = "expense"
* Balance → Income - Expense

---

## 🔐 Access Control

| Role    | Permissions              |
| ------- | ------------------------ |
| ADMIN   | Full access              |
| ANALYST | View records + dashboard |
| VIEWER  | Dashboard only           |

---

## ⚠️ Assumptions Made

* Roles are predefined (ADMIN, ANALYST, VIEWER)
* Authentication is simplified using Basic Auth
* No frontend is included (backend-only project)
* Financial records are stored without user-level ownership
* Input validation is basic for simplicity

---

## 🔄 Trade-offs Considered

* Used Basic Authentication instead of JWT to keep the system simple and focused on core requirements
* Avoided DTO and mapping layers to reduce complexity
* Used a simple database schema instead of complex relationships
* Focused more on clarity and structure rather than advanced optimizations

---

## ⭐ Additional Thoughtfulness

* Clean layered architecture (Controller → Service → Repository)
* Use of Service Interfaces for better design
* Role-based access control using Spring Security
* Simple and readable API design
* Easily extendable for future enhancements like JWT authentication or user-specific data

---

## ✅ Conclusion

This project demonstrates backend development skills including API design, data handling, role-based access control, and clean architecture, while maintaining simplicity and clarity.
