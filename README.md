# 🏦 VBS — Virtual Banking System

### Full-Stack Banking Management Application

**A banking simulation built with Java, Spring Boot, MySQL, HTML, CSS, and JavaScript.**

---

## 📖 Project Overview

The **Virtual Banking System (VBS)** is a full-stack web application designed to simulate essential banking operations through a user-friendly web interface.

The system provides separate **Customer** and **Admin** interfaces, allowing users to manage accounts, perform financial transactions, check balances, and review transaction history.

The application uses **Spring Boot REST APIs** to connect the frontend with the backend. **Spring Data JPA** handles database interactions with MySQL.

This project demonstrates practical concepts in full-stack development, REST API design, database management, input validation, and banking transaction processing.

> ⚠️ **Educational Project**
>
> VBS is a banking simulation for learning and demonstration purposes. Do not use real banking credentials, personal financial information, or actual account details.

---

## 🎬 Project Demonstration

Watch the complete Virtual Banking System demonstration to explore its features and functionality.



https://github.com/user-attachments/assets/08b7133f-5b33-4b4b-bf37-cc07679e75ee



The demonstration covers the application's main features, including customer operations, banking transactions, transaction history, and admin management.

---

## ✨ Key Features

### 👤 Customer Module

The Customer Module provides tools for managing accounts and performing everyday banking operations.

| Feature | Description |
|---|---|
| 📝 **Account Registration** | Create a new customer account using the registration form. |
| 🔐 **Login** | Access the customer interface using registered credentials. |
| 💰 **Balance Inquiry** | Check the current account balance. |
| 📥 **Deposit** | Add simulated funds to an account. |
| 📤 **Withdrawal** | Withdraw funds when the available balance is sufficient. |
| 💸 **Fund Transfer** | Transfer funds to another registered user. |
| 📘 **Transaction Passbook** | Review previous banking transactions. |
| ⚙️ **Profile Management** | Update supported account information. |

### 🛠️ Admin Module

The Admin Module provides functionality for managing users and reviewing supported system activity.

| Feature | Description |
|---|---|
| 👥 **User Management** | View and manage registered users. |
| 🔍 **User Search** | Find users by searching with a keyword. |
| 📊 **User Sorting** | Organize user records in the admin interface. |
| ➕ **Add User** | Create a user through the admin operation. |
| 🗑️ **Delete User** | Remove a user through the admin operation. |
| 📋 **Activity History** | Review recorded activity for supported operations. |

### ✅ Validation and Banking Logic

- **Email Validation** — Checks the format of email addresses.
- **Password Validation** — Checks passwords against the application's form rules.
- **Overdraft Prevention** — Checks available funds before allowing withdrawals.
- **Balance Updates** — Updates account balances during supported banking operations.
- **Transaction Recording** — Maintains transaction records for the passbook.
- **Activity Tracking** — Records supported application operations.

---

## 🧰 Technology Stack

| Technology | Purpose |
|---|---|
| ☕ **Java 17** | Backend programming language |
| 🌱 **Spring Boot** | Backend application and REST API development |
| 🗄️ **MySQL** | Relational database management |
| 🔗 **Spring Data JPA** | Database access and entity persistence |
| 🌐 **HTML5** | Web page structure |
| 🎨 **CSS3** | User interface styling |
| ⚡ **JavaScript** | Frontend interactions and API requests |
| 📦 **Maven** | Dependency management and project builds |
| 🔧 **Git** | Version control |

---

## 🏗️ System Architecture

The application connects the frontend, backend, and database to support banking operations.

```text
┌─────────────────────────────────────┐
│            Web Browser              │
│                                     │
│       HTML · CSS · JavaScript       │
└──────────────────┬──────────────────┘
                   │
              HTTP Requests
                   │
                   ▼
┌─────────────────────────────────────┐
│          Spring Boot Backend        │
│                                     │
│           REST Controllers          │
│          Banking Operations         │
└──────────────────┬──────────────────┘
                   │
                   ▼
┌─────────────────────────────────────┐
│           Spring Data JPA           │
│                                     │
│           Repositories              │
└──────────────────┬──────────────────┘
                   │
                   ▼
┌─────────────────────────────────────┐
│              MySQL                  │
│                                     │
│    Users · Transactions · History   │
└─────────────────────────────────────┘
```

### 🔄 Application Workflow

1. The user performs an action through the web interface.
2. JavaScript sends an HTTP request to the Spring Boot backend.
3. The controller receives the request.
4. The backend processes the requested operation.
5. Spring Data JPA accesses or updates database records as needed.
6. The backend returns a response.
7. The frontend displays the result to the user.

---

## 🏦 Banking Operations

### 📝 1. Account Registration

New customers can create an account by providing the required registration details.

**Process**

1. Open the registration page.
2. Enter the required account information.
3. Submit the registration form.
4. The application validates the provided information.
5. The account is created when registration succeeds.

### 🔐 2. Login

Registered users can enter their credentials to access the application.

**Process**

1. Open the login page.
2. Enter the registered username and password.
3. Submit the login form.
4. The application checks the credentials.
5. On successful login, the user can access the corresponding interface.

### 📥 3. Deposit

Customers can add simulated funds to their accounts.

**Process**

1. Open the deposit form.
2. Enter the deposit amount.
3. Submit the request.
4. The backend processes the deposit and updates the balance.
5. Review the updated balance and transaction record.

### 📤 4. Withdrawal

Customers can withdraw simulated funds from their accounts.

**Process**

1. Open the withdrawal form.
2. Enter the withdrawal amount.
3. Submit the request.
4. The backend checks the available balance.
5. If sufficient funds are available, the withdrawal is processed.

The overdraft check helps prevent withdrawals that exceed the available balance.

### 💸 5. Fund Transfer

Customers can transfer simulated funds to another registered user.

**Process**

1. Open the transfer form.
2. Enter the recipient's username.
3. Enter the transfer amount.
4. Submit the request.
5. The backend processes the transfer and updates the relevant balances.
6. Review the transaction in the passbook.

### 📘 6. Transaction Passbook

The passbook allows customers to review their recorded banking transactions.

Transaction records include information such as

- **Transaction Amount**
- **Transaction Description**
- **Recorded Balance**
- **Transaction Date**

### 📋 7. Activity History

The activity history provides records of supported application operations.

It helps administrators review recorded activity through descriptions and dates.

---

## 📂 Project Structure

```text
VBS/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/
│   │   │   └── com/vbs/demo/
│   │   │       │
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── models/
│   │   │       └── repositories/
│   │   │
│   │   └── resources/
│   │       │
│   │       ├── static/
│   │       └── application.properties
│   │
│   └── test/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
├── vbs-demo.mp4
└── README.md
```

### 📁 Main Components

| Component | Responsibility |
|---|---|
| **controller/** | Handles HTTP requests and responses. |
| **dto/** | Defines data objects used to exchange information. |
| **models/** | Defines application entities. |
| **repositories/** | Provides database access through Spring Data JPA. |
| **static/** | Contains frontend pages, styles, and scripts. |
| **application.properties** | Stores application configuration. |
| **pom.xml** | Defines dependencies and Maven build settings. |
| **vbs-demo.mp4** | Contains the project demonstration video. |

---

## 🗃️ Database Models

### 👤 User

Stores user account and profile information.

| Field | Description |
|---|---|
| `id` | Unique user identifier |
| `username` | Username used by the application |
| `password` | Account credential field |
| `email` | User email address |
| `name` | User's name |
| `role` | Customer or admin role |
| `balance` | Current simulated account balance |

### 💳 Transaction

Stores information about banking transactions.

| Field | Description |
|---|---|
| `id` | Unique transaction identifier |
| `userId` | Associated user identifier |
| `amount` | Transaction amount |
| `currBalance` | Balance recorded for the transaction |
| `description` | Transaction description |
| `date` | Transaction date |

### 📋 History

Stores activity records for supported operations.

| Field | Description |
|---|---|
| `id` | Unique history identifier |
| `description` | Description of the activity |
| `date` | Date of the activity |

---

## 🔌 REST API Documentation

### 🌐 Base URL

```text
http://localhost:8081
```

### 👤 Account APIs

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/register` | Register a user |
| `POST` | `/login` | Log in to the application |
| `GET` | `/get-details/{id}` | Retrieve user details |
| `POST` | `/update` | Update profile information |

### 💰 Banking APIs

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/deposit` | Deposit funds |
| `POST` | `/withdraw` | Withdraw funds |
| `POST` | `/transfer` | Transfer funds to another user |
| `GET` | `/passbook/{id}` | Retrieve transaction history |

### 🛠️ Admin APIs

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/users` | List registered users |
| `GET` | `/users/{keyword}` | Search for users |
| `POST` | `/add/{adminId}` | Add a user through an admin operation |
| `DELETE` | `/delete-user/{userId}/admin/{adminId}` | Delete a user through an admin operation |
| `GET` | `/histories` | Retrieve activity history |

---

## 📡 Example API Requests

The following examples use fictional account information for local testing.

### 📝 Register a User

**Endpoint** — `POST /register`

```json
{
  "username": "john123",
  "password": "Pass123!",
  "email": "john123@example.com",
  "name": "John Doe",
  "role": "customer",
  "balance": 0
}
```

### 📥 Deposit Funds

**Endpoint** — `POST /deposit`

```json
{
  "id": 1,
  "amount": 500
}
```

### 📤 Withdraw Funds

**Endpoint** — `POST /withdraw`

```json
{
  "id": 1,
  "amount": 200
}
```

### 💸 Transfer Funds

**Endpoint** — `POST /transfer`

```json
{
  "id": 1,
  "username": "jane",
  "amount": 100
}
```

> Use the IDs and usernames of fictional accounts created in your local database.

---

## ⚙️ Installation and Setup

Follow these steps to run VBS on your local machine.

### 📋 Prerequisites

| Requirement | Version |
|---|---|
| ☕ **Java JDK** | 17 or later |
| 🗄️ **MySQL** | 8 or later |
| 📦 **Maven** | 3.6 or later |
| 🔧 **Git** | Recent version |

### 1️⃣ Get the Project

Clone or download the VBS repository.

Open a terminal in the project directory.

```bash
cd VBS
```

### 2️⃣ Create the Database

Open MySQL and execute the following SQL command.

```sql
CREATE DATABASE springtest;
```

### 3️⃣ Configure the Database

Open the configuration file.

```text
src/main/resources/application.properties
```

Set your local MySQL connection details.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/springtest
spring.datasource.username=root
spring.datasource.password=YOUR_LOCAL_PASSWORD

server.port=8081
```

Replace `YOUR_LOCAL_PASSWORD` with your local MySQL password.

> 🔒 Keep database credentials private. Avoid committing real passwords to GitHub.

### 4️⃣ Build the Application

Run the following command from the project directory.

```bash
mvn clean package
```

### 5️⃣ Start the Application

Run the Spring Boot application.

```bash
mvn spring-boot:run
```

### 6️⃣ Open the Application

Once the application starts successfully, open the following address in your browser.

```text
http://localhost:8081/home.html
```

### 🪟 Running with the Maven Wrapper on Windows

The project includes Maven Wrapper files.

You can use these commands on Windows if Maven is not installed globally.

```powershell
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

---

## 🔐 Security Considerations

VBS is designed for educational purposes.

Before using a banking application in a production environment, additional security and financial integrity measures would be required.

- **Password Hashing** — Store passwords using a suitable password-hashing algorithm.
- **Authentication** — Implement secure server-side authentication and session management.
- **Authorization** — Enforce access permissions for customer and admin operations.
- **Transaction Integrity** — Use database transactions and concurrency controls for balance updates.
- **Input Validation** — Validate incoming requests on the server.
- **Credential Management** — Keep database passwords and other secrets outside source control.
- **Security Testing** — Test the application for common web vulnerabilities.

> ⚠️ **Important**
>
> This application is intended for learning and demonstration. Never use it to process real financial transactions.

---

## 🚀 Future Improvements

Potential enhancements for future versions include

- 🔑 **Spring Security Integration** — Strengthen authentication and authorization.
- 🧪 **Automated Testing** — Add tests for banking operations and API endpoints.
- 📊 **Dashboard Analytics** — Display transaction summaries using charts.
- 📄 **Statement Export** — Export transaction history to PDF or CSV.
- 🔍 **Transaction Filtering** — Filter records by date and transaction type.
- 📧 **Email Notifications** — Notify users about account activity.
- 🐳 **Docker Support** — Simplify application and database setup.
- 📱 **Responsive Design** — Improve the interface for smaller screens.

---

## 🎯 Learning Outcomes

This project provides hands-on experience with

- ☕ **Java Programming** — Applying object-oriented programming concepts.
- 🌱 **Spring Boot** — Developing backend web applications.
- 🔌 **REST APIs** — Designing endpoints and handling HTTP requests.
- 🗄️ **MySQL** — Managing relational database records.
- 🔗 **Spring Data JPA** — Working with entities and repositories.
- 🌐 **Frontend Development** — Building interfaces with HTML, CSS, and JavaScript.
- 💰 **Banking Logic** — Processing deposits, withdrawals, and transfers.
- ✅ **Input Validation** — Checking data before processing operations.
- 🔧 **Git** — Managing source code and project changes.
- 🏗️ **Full-Stack Development** — Connecting frontend, backend, and database components.

---

## 🤝 Contributing

Suggestions and improvements are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Make your changes.
4. Commit your changes.
5. Push your branch.
6. Open a pull request.

### Example Commands

```bash
git checkout -b feature/your-feature
```

```bash
git add .
git commit -m "Add new feature"
git push origin feature/your-feature
```

---

## 👨‍💻 Author

**Tinesh Bhangale**

**Project** — Virtual Banking System (VBS)

**Technology Stack** — Java, Spring Boot, MySQL, HTML, CSS, and JavaScript

---

## ⭐ Support the Project

If you find this project useful for learning full-stack development, consider giving the repository a star.

---

**🏦 Virtual Banking System (VBS)**

*Built for learning full-stack development and banking application fundamentals.*



