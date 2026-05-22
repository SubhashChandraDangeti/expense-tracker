💰 Expense Tracker

A full-stack web application to track your personal expenses with JWT authentication, category-based analytics, and a clean dashboard.

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.3-green?style=for-the-badge&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![HTML](https://img.shields.io/badge/HTML5-CSS3-red?style=for-the-badge&logo=html5)

---

## ✨ Features

- 🔐 **JWT Authentication** — Secure login & registration
- 📊 **Interactive Dashboard** — Pie charts showing spending by category
- ➕ **Add Expenses** — Title, amount, category, date and notes
- 🗑️ **Delete Expenses** — Remove unwanted entries instantly
- 📱 **Responsive Design** — Works on desktop and mobile
- 🏷️ **6 Categories** — Food, Travel, Bills, Shopping, Health, Other

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.2.3 |
| Security | Spring Security, JWT (jjwt 0.11.5) |
| Database | MySQL 8, Spring Data JPA, Hibernate |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Charts | Chart.js |
| Build | Maven |

---

## 📁 Project Structure


expense-tracker/
├── src/main/java/com/example/expense_tracker/
│   ├── controller/
│   │   ├── AuthController.java
│   │   └── ExpenseController.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Expense.java
│   │   ├── Category.java
│   │   └── dto/
│   ├── repository/
│   ├── security/
│   │   ├── JwtUtil.java
│   │   ├── JwtFilter.java
│   │   └── SecurityConfig.java
│   └── service/
│       ├── AuthService.java
│       └── ExpenseService.java
└── src/main/resources/
    ├── static/
    │   ├── index.html
    │   ├── register.html
    │   ├── dashboard.html
    │   └── style.css
    └── application.properties




## 🚀 Getting Started

### Prerequisites

- Java 17+
- MySQL 8+
- Maven

### Installation

**1. Clone the repository**
bash
git clone https://github.com/goutham-hari/expense-tracker.git


**2. Create MySQL database**
sql
CREATE DATABASE expense_tracker;
USE expense_tracker;
INSERT INTO categories (name) VALUES
('Food'), ('Travel'), ('Bills'),
('Shopping'), ('Health'), ('Other');


**3. Configure database**

Edit `src/main/resources/application.properties`:
properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=root
spring.datasource.password=your_password


**4. Run the application**
bash
./mvnw spring-boot:run


**5. Open in browser**

http://localhost:8080/index.html




## 🔌 API Endpoints

### Auth
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Expenses
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/expenses` | Get all expenses |
| POST | `/api/expenses` | Add new expense |
| DELETE | `/api/expenses/{id}` | Delete expense |


<img width="1912" height="887" alt="Screenshot 2026-04-04 210852" src="https://github.com/user-attachments/assets/57173343-b8a6-4f82-a093-02314fdcf0e9" />

<img width="1901" height="911" alt="Screenshot 2026-04-04 210825" src="https://github.com/user-attachments/assets/0198a75a-473d-4b3b-b118-db23b80197bd" />

## 🚀 Live Demo

**[https://expense-tracker-562939346679.asia-south1.run.app](https://expense-tracker-562939346679.asia-south1.run.app)**

## ☁️ Google Cloud Deployment

This application is deployed on **Google Cloud Run** and uses a free **Aiven MySQL** database.

**1. Create a Database**
- Create a free MySQL database on [Aiven](https://console.aiven.io/).
- Note down your Service URI (e.g., `mysql://avnadmin:PASSWORD@HOST:PORT/defaultdb`).

**2. Deploy to Google Cloud Run**
Run the following command from the root of the project to build and deploy directly to Cloud Run:
```bash
gcloud run deploy expense-tracker \
  --source . \
  --platform managed \
  --region asia-south1 \
  --allow-unauthenticated \
  --set-env-vars DB_URL="jdbc:mysql://<AIVEN_HOST>:<AIVEN_PORT>/defaultdb?sslMode=REQUIRED",DB_USER="<AIVEN_USER>",DB_PASSWORD="<AIVEN_PASSWORD>"
```

**3. Seed Categories**
Don't forget to run the `INSERT INTO categories` SQL script on your new database so that the application has the necessary categories for expenses!
