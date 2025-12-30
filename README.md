# 🛒 E-Commerce Backend (Spring Boot)

This repository contains the backend implementation of an E-Commerce application built using **Spring Boot**.  
It provides RESTful APIs for managing users, products, authentication, orders, and payments, designed to be consumed by a React frontend.

---

## 🚀 Features

- User authentication & authorization (JWT-based)
- Role-based access control (Admin / User)
- Product management (CRUD operations)
- Category-wise product listing
- Cart and order management
- Secure REST APIs
- Database integration using JPA & Hibernate
- Clean layered architecture (Controller, Service, Repository)

---

## 🛠️ Tech Stack

- **Backend Framework:** Spring Boot  
- **Language:** Java  
- **Database:** MySQL  
- **ORM:** JPA / Hibernate  
- **Security:** Spring Security + JWT  
- **Build Tool:** Maven  
- **Version Control:** Git & GitHub  

---

## 📂 Project Structure

src/main/java/com/mahaveer/ecommerce
│
├── controller # REST Controllers
├── service # Business logic
├── repository # JPA Repositories
├── entity # Database entities
├── dto # Data Transfer Objects
├── security # JWT & Spring Security config
└── EcommerceApplication.java


## ⚙️ Configuration

Update database and JWT details in `application.properties` or `application.yml`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=your_username
spring.datasource.password=your_password

jwt.secret=your_jwt_secret


▶️ How to Run the Project
Clone the repository:

bash
Copy code
git clone https://github.com/Jitendra-Kumar7078/e-commerce-backend.git
Navigate to the project directory:

bash
Copy code
cd e-commerce-backend
Build and run the application:

bash
Copy code
mvn spring-boot:run
Server will start at:

http://localhost:8080
🔗 Frontend Repository
The frontend for this project is built using React and is available separately:

👉 Frontend Repo: https://github.com/Jitendra-Kumar7078/e-commerce

📌 Future Enhancements
Payment gateway integration (Razorpay)

Order tracking system

Admin dashboard APIs

Cloud deployment (Render / Railway)

API documentation using Swagger

👨‍💻 Author
Jitendra Kumar
-the_mahaveer's_umpire

GitHub: https://github.com/Jitendra-Kumar7078

LinkedIn: https://www.linkedin.com/in/jitendra-kumar-b5a208323/

⭐ If you like this project
Give it a ⭐ on GitHub — it helps a lot!


