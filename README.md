# 🧵 Handloom E-Commerce Backend

A full-stack backend application built using **Spring Boot**, **MySQL**, and **JWT Authentication** for managing users and products in a Handloom e-commerce platform.



## 🚀 Features

* ✅ User Registration & Login
* 🔐 JWT Authentication (Token-based security)
* 🛍️ Product APIs (Create, Read)
* 🗄️ MySQL Database Integration
* 🔒 Spring Security Configuration
* 📦 RESTful API Design

---

## 🛠️ Tech Stack

* **Backend:** Spring Boot (Java 17)
* **Database:** MySQL
* **Security:** Spring Security + JWT
* **Build Tool:** Maven
* **ORM:** Spring Data JPA

---

## 📂 Project Structure

```
com.example.demo
│── controller        # REST Controllers
│── service1          # Service Interfaces
│── service.impl      # Service Implementations
│── repository        # JPA Repositories
│── model             # Entity Classes
│── dto               # Request/Response DTOs
│── config            # Security & JWT Config
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```
git clone https://github.com/your-username/handloom-backend.git
cd handloom-backend
```

---

### 2️⃣ Configure MySQL

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/handloom_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Run the Application

```
mvn spring-boot:run
```

Server starts at:

```
http://localhost:8081
```

---

## 🔑 API Endpoints

### 📌 Auth APIs

#### 🔹 Register User

```
POST /auth/register
```

**Request Body:**

```json
{
  "username": "Akshaya",
  "email": "akshayajujjavarapu8@gmail.com",
  "password": "12345678"
}
```

**Response:**

```
User Registered Successfully
```

---

#### 🔹 Login User

```
POST /auth/login
```

**Request Body:**

```json
{
  "email": "akshayajujjavarapu8@gmail.com",
  "password": "12345678"
}
```

**Response:**

```
<JWT_TOKEN>
```

---

### 📌 Product APIs

#### 🔹 Get All Products

```
GET /api/products
```

---

#### 🔹 Add Product

```
POST /api/products
```

---

## 🔐 Security

* Passwords are encrypted using **BCrypt**
* JWT token used for authentication
* `/auth/**` endpoints are public
* Other endpoints are secured

---

## 🧪 Testing

Use **Postman** to test APIs:

* Set method to `POST`
* Use `raw → JSON`
* Add header:

```
Content-Type: application/json
```

---

## 📌 Future Improvements

* ✅ Role-based authorization (ADMIN / USER)
* 🛒 Cart & Order module
* 💳 Payment integration
* 🌐 Deployment (AWS / Render)

---

## 👩‍💻 Author

**Akshaya J**
