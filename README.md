# 💰 Finance Management Backend System

## 📌 Project Overview

This project is a **Finance Data Processing and Access Control Backend System** built using **Spring Boot**.
It allows users to manage financial records (income & expenses) with **role-based access control**, filtering, pagination, and analytics.

---

## 🚀 Tech Stack

* Java 21
* Spring Boot 3.2.5
* Spring Data JPA
* MySQL
* Maven
* Swagger (OpenAPI)

---

## 🔐 Roles & Access Control

| Role    | Permissions                          |
| ------- | ------------------------------------ |
| VIEWER  | View records only                    |
| ANALYST | View + Summary                       |
| ADMIN   | Full access (Create, Update, Delete) |

---

## ✨ Features

### ✅ User Management

* Create user
* Get all users
* Update user role

---

### ✅ Financial Records

* Create record
* Get all records
* Update record
* Delete record

---

### ✅ Filtering

* Filter by:

  * Type (income / expense)
  * Category
  * Date

---

### ✅ Pagination

* Fetch records page-wise

```bash
GET /records?page=0&size=2
```

---

### ✅ Search

* Search records by keyword (notes)

```bash
GET /records/search?keyword=salary
```

---

### ✅ Dashboard Summary

* Total Income
* Total Expense
* Net Balance

---

### ✅ Swagger API Documentation

👉 Open in browser:

```bash
http://localhost:8081/swagger-ui/index.html
```

---

## 📡 API Endpoints

### 🔹 User APIs

| Method | Endpoint         | Description      |
| ------ | ---------------- | ---------------- |
| POST   | /users           | Create user      |
| GET    | /users           | Get all users    |
| PUT    | /users/{id}/role | Update user role |

---

### 🔹 Financial APIs

| Method | Endpoint      | Description             |
| ------ | ------------- | ----------------------- |
| POST   | /records      | Create record (ADMIN)   |
| GET    | /records      | Get records (All roles) |
| PUT    | /records/{id} | Update record (ADMIN)   |
| DELETE | /records/{id} | Delete record (ADMIN)   |

---

### 🔹 Extra APIs

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| GET    | /records/summary | Dashboard summary |
| GET    | /records/search  | Search records    |

---

## 📥 Sample Request

### Create Record

```json
{
  "amount": 5000,
  "type": "income",
  "category": "salary",
  "date": "2025-03-30",
  "notes": "monthly salary"
}
```

---

## ⚠️ Important Notes

* Role must be passed in **Header**

```bash
role: ADMIN
```

---

## 🛠️ How to Run

1. Clone the repository

```bash
git clone <your-repo-url>
```

2. Open in IDE (IntelliJ / Eclipse)

3. Configure MySQL in `application.properties`

4. Run project

```bash
mvn spring-boot:run
```

5. Access Swagger

```bash
http://localhost:8081/swagger-ui/index.html
```

---

## 🏁 Final Status
```
✔ CRUD APIs
✔ Role-based Access Control
✔ Filtering
✔ Pagination
✔ Search
✔ Dashboard Analytics
✔ Swagger Documentation
```
---

## 👨‍💻 Author

**Krantikumar Patil**

---
