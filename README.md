# E-Commerce Backend System

## 📌 Overview

The **E-Commerce Backend System** is a RESTful web application developed using **Java**, **Spring Boot**, **Spring Data JPA**, and **MySQL**. It provides backend services for managing users, product categories, and products. The application follows a layered architecture (Controller → Service → Repository) and exposes REST APIs that can be tested using Postman.

---

## 🚀 Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Postman
* Git & GitHub

---

## ✨ Features

### User Module

* User Registration
* User Login
* Duplicate Email Validation

### Category Module

* Add Category
* View All Categories
* Update Category
* Delete Category
* Duplicate Category Validation

### Product Module

* Add Product
* View All Products
* View Product by ID
* Update Product
* Delete Product
* Search Products by Name

### Additional Features

* RESTful API Development
* Global Exception Handling
* Proper HTTP Status Codes using ResponseEntity
* MySQL Database Integration
* Layered Architecture (Controller, Service, Repository)

---

## 🛠️ Project Structure

```text
src
├── controller
├── entity
├── exception
├── repository
├── service
└── EcommerceApplication.java
```

---

## 🗄️ Database Tables

* Users
* Categories
* Products

### Entity Relationship

* One Category → Many Products

---

## 📡 REST API Endpoints

### User APIs

| Method | Endpoint        | Description         |
| ------ | --------------- | ------------------- |
| POST   | /users/register | Register a new user |
| POST   | /users/login    | Login user          |

### Category APIs

| Method | Endpoint         | Description        |
| ------ | ---------------- | ------------------ |
| POST   | /categories      | Add Category       |
| GET    | /categories      | Get All Categories |
| PUT    | /categories/{id} | Update Category    |
| DELETE | /categories/{id} | Delete Category    |

### Product APIs

| Method | Endpoint                     | Description       |
| ------ | ---------------------------- | ----------------- |
| POST   | /products                    | Add Product       |
| GET    | /products                    | Get All Products  |
| GET    | /products/{id}               | Get Product By ID |
| PUT    | /products/{id}               | Update Product    |
| DELETE | /products/{id}               | Delete Product    |
| GET    | /products/search?name={name} | Search Product    |

---

## ▶️ How to Run the Project

1. Clone the repository.
2. Create a MySQL database named `ecommerce_db`.
3. Update the database configuration in `application.properties`.
4. Run the Spring Boot application.
5. Test the APIs using Postman.

---

## 📬 API Testing

All REST APIs were tested successfully using **Postman**.

---

## 📈 Future Enhancements

* JWT Authentication
* Spring Security
* Shopping Cart
* Order Management
* Payment Integration
* Frontend Integration (React or Angular)
* Docker Deployment

---

## 👩‍💻 Author

**SHAIK BABA SHAREEF**

Computer Science Engineering Student

Java & Spring Boot Developer
