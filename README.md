# 🏦 Virtual Banking System (VBS)

### A full-stack banking simulation built as a Value-Based Studies project

The **Virtual Banking System (VBS)** is a web application for exploring how everyday banking operations can be handled in software. It includes separate customer and admin dashboards, simulated account transactions, transaction records, and account-management tools.

The application connects a browser-based frontend to a Java backend and a MySQL database. It was built to practise full-stack development, REST APIs, database persistence, and the implementation of banking workflows.

> ⚠️ **Educational project:** VBS is for learning and demonstration. It is not a real banking service. Do not use real account details, passwords, or financial information.

---

## 🎬 Project Demo

**Watch the application demo:**



https://github.com/user-attachments/assets/4a32c8ef-d54f-434a-8c02-45e52c224e8b





---

## ✨ Features

### 👤 Customer Dashboard

- **Account overview** — Displays a welcome message, user ID, and available balance.
- **Deposit** — Add simulated funds to an account.
- **Withdraw** — Withdraw simulated funds, with an insufficient-balance check.
- **Transfer** — Send simulated funds to another user by username.
- **Passbook** — View recorded account transactions.
- **Update profile** — Change supported account details.
- **Monthly summary** — Access a summary view for account activity.
- **Transaction alerts** — Access transaction-alert features.
- **Savings goal** — Access a savings-goal feature.
- **Report a transaction** — Start a transaction-report flow.
- **Download statement** — Access a statement-download option.
- **Logout** — Leave the customer dashboard.

### 🛡️ Admin Dashboard

- **Dashboard statistics** — Displays total users, total balance, average balance, and active users.
- **Add new user** — Create a customer account from the admin dashboard.
- **Search users** — Find customers by username.
- **Sort users** — Organize the customer list by a selected field and order.
- **View user** — Open a customer's details.
- **View transactions** — Review a selected customer's transaction records.
- **Freeze account** — Access the account-freezing action.
- **Delete user** — Access the account-deletion action.
- **Review transaction reports** — Open the transaction-report review option.
- **Download customer list** — Export the customer-list option.
- **Activity history** — View recorded admin account-creation and account-deletion activity.

### 💳 Transaction and Account Rules

- Withdrawals are rejected when the available balance is insufficient.
- Transfers check that the recipient exists.
- Transfers to the same account are not allowed.
- Transfer amounts below 1 are rejected.
- Transfers are rejected when the sender does not have enough funds.
- A successful transfer records activity for both the sender and recipient.
- A customer account can be deleted only when its balance is zero.

---

## 🧰 Technology Stack

| Technology | Purpose |
|---|---|
| ☕ **Java 17** | Backend application and banking logic |
| 🌱 **Spring Boot** | Runs the backend application |
| 🌐 **Spring MVC** | Handles web and REST requests |
| 🔗 **Spring Data JPA** | Provides database access |
| 🗄️ **Hibernate** | Maps Java entities to database tables |
| 🐬 **MySQL** | Stores user, transaction, and history records |
| 🧱 **HTML5** | Structures the web pages |
| 🎨 **CSS** | Styles the customer and admin interfaces |
| ⚡ **Vanilla JavaScript** | Handles frontend interactions and backend requests |
| 📦 **Maven** | Manages dependencies and builds the project |

---

## 🔄 How the Application Works

1. A customer or admin uses a page in the browser.
2. The frontend sends a request to a Spring MVC controller.
3. The backend processes the requested operation.
4. Spring Data JPA and Hibernate access or update MySQL records.
5. The backend returns a response for the frontend to display.

```text
Browser
HTML · CSS · JavaScript
        │
        │ HTTP requests
        ▼
Spring Boot application
Controllers · Banking operations
        │
        │ Spring Data JPA · Hibernate
        ▼
MySQL
Users · Transactions · Activity history
```

---

## 🖥️ Application Pages

The frontend files are located in `src/main/resources/static/`.

| Page | Purpose |
|---|---|
| `home.html` | Landing page with login and signup options |
| `signup.html` | Customer registration |
| `login.html` | Login form |
| `dashboard.html` | Customer account overview and banking actions |
| `passbook.html` | Customer transaction records |
| `admin.html` | Admin dashboard, customer list, and management actions |
| `history.html` | Admin activity history |

---

## 🔌 REST API Overview

The backend runs on port `8081` by default.

### 👤 User and Account Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/register` | Register a user |
| `POST` | `/login` | Check login details |
| `GET` | `/get-details/{id}` | Retrieve a user's username and balance |
| `POST` | `/update` | Update supported profile information |

### 💸 Transaction Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/deposit` | Deposit simulated funds |
| `POST` | `/withdraw` | Withdraw simulated funds |
| `POST` | `/transfer` | Transfer funds to another user |
| `GET` | `/passbook/{id}` | Retrieve a user's transaction records |

### 🛠️ Admin Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/users?sortBy={field}&order={asc\|desc}` | List customers with sorting |
| `GET` | `/users/{keyword}` | Search customer usernames |
| `POST` | `/add/{adminId}` | Add a customer account |
| `DELETE` | `/delete-user/{userId}/admin/{adminId}` | Delete an eligible customer |
| `GET` | `/histories` | Retrieve recorded admin activity |

---

## 🚀 Run the Project Locally

### Requirements

- **JDK 17 or later**
- **MySQL**
- **Maven**, or the Maven Wrapper included in the project

### 1. Clone the repository

```bash
git clone https://github.com/tineshbhangale7/VBS.git
cd VBS
```

If your repository uses a different URL, copy it from GitHub using **Code → HTTPS**.

### 2. Create a MySQL database

For example:

```sql
CREATE DATABASE springtest;
```

### 3. Configure the database connection

Edit `src/main/resources/application.properties` and enter your local MySQL details:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/springtest
spring.datasource.username=root
spring.datasource.password=YOUR_LOCAL_PASSWORD
server.port=8081
```

Replace `YOUR_LOCAL_PASSWORD` with your local database password. Keep real credentials out of GitHub.

### 4. Start the application

**Windows PowerShell:**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS or Linux:**

```bash
./mvnw spring-boot:run
```

If Maven is installed, you can also run:

```bash
mvn spring-boot:run
```

### 5. Open the application

When the backend is running, visit:

```text
http://localhost:8081/home.html
```

Make sure MySQL is running and the database settings match your local setup.

---

## 📂 Project Structure

```text
VBS/
├── src/
│   ├── main/
│   │   ├── java/com/vbs/demo/
│   │   │   ├── controller/     # User, transaction, and history endpoints
│   │   │   ├── dto/            # Request and display data objects
│   │   │   ├── models/         # User, transaction, and history entities
│   │   │   └── repositories/   # Spring Data JPA repositories
│   │   └── resources/
│   │       ├── static/         # HTML pages and frontend files
│   │       └── application.properties
│   └── test/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 📚 Learning Outcomes

Working on VBS provided practice with:

- Connecting frontend pages to backend REST endpoints.
- Organizing a Java application into controllers, DTOs, models, and repositories.
- Persisting data with Spring Data JPA, Hibernate, and MySQL.
- Implementing account and transaction workflows.
- Applying business rules to deposits, withdrawals, transfers, and account deletion.
- Creating customer and admin interfaces for different application tasks.
- Recording transactions and selected admin activity.
- Documenting a full-stack application.

---

## 🔐 Scope and Security

VBS is an educational demo and should not be used for real accounts or financial transactions. A production banking application would need stronger authentication and authorization, password hashing, comprehensive server-side validation, secure secret management, and robust transaction and concurrency controls.

---

## 👨‍💻 Author

**Tinesh Bhangale**  
Computer Engineering student

- **GitHub:** [tineshbhangale7](https://github.com/tineshbhangale7)
- **LinkedIn:** [Tinesh Bhangale](https://linkedin.com/in/tineshbhangale7)

---

*Built as a Value-Based Studies project to practise full-stack application development.*
