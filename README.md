# VBS — Virtual Banking System

A full-stack banking application built with Spring Boot, MySQL, and HTML, CSS, and JavaScript. It demonstrates account management, banking transactions, and activity history.

> **Educational project:** This application is a demo, not a real banking service. Do not use real account details or passwords.

## Features

- Customer and admin pages
- Account registration and login
- Deposits, withdrawals, and transfers between users
- Balance checks and overdraft prevention
- Transaction passbook
- Admin user search, sorting, and management
- Activity history for supported operations
- Form validation for email and password fields

## Technology

| Area | Technology |
|---|---|
| Backend | Java 17, Spring Boot |
| Database | MySQL, Spring Data JPA |
| Frontend | HTML, CSS, JavaScript |
| Build tool | Maven |
| Default port | `8081` |

Check `pom.xml` for the exact Spring Boot version.

## Requirements

- Java 17 or later
- MySQL 8 or later
- Maven 3.6 or later

## Run locally

1. Clone the repository and enter its folder:

   ```bash
   git clone https://github.com/tineshbbhangale7/VBS.git
   cd VBS
   ```

2. Create the database:

   ```sql
   CREATE DATABASE springtest;
   ```

3. Configure the database connection in `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/springtest
   spring.datasource.username=root
   spring.datasource.password=YOUR_LOCAL_PASSWORD
   server.port=8081
   ```

   Replace `YOUR_LOCAL_PASSWORD` with your local MySQL password. Keep personal credentials out of GitHub.

4. Build and run the application:

   ```bash
   mvn clean package
   mvn spring-boot:run
   ```

5. Open the home page:

   ```text
   http://localhost:8081/home.html
   ```

## API overview

| Endpoint | Method | Description |
|---|---|---|
| `/register` | POST | Register a user |
| `/login` | POST | Log in |
| `/get-details/{id}` | GET | Retrieve user details |
| `/update` | POST | Update profile information |
| `/deposit` | POST | Deposit funds |
| `/withdraw` | POST | Withdraw funds |
| `/transfer` | POST | Transfer funds to another user |
| `/passbook/{id}` | GET | View a user's transactions |
| `/users` | GET | List users |
| `/users/{keyword}` | GET | Search users |
| `/add/{adminId}` | POST | Add a user as an admin |
| `/delete-user/{userId}/admin/{adminId}` | DELETE | Delete a user as an admin |
| `/histories` | GET | View activity history |

## Example requests

Register a user:

```bash
curl -X POST http://localhost:8081/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john123","password":"Pass123!","email":"john123@example.com","name":"John Doe","role":"customer","balance":0}'
```

Deposit funds:

```bash
curl -X POST http://localhost:8081/deposit \
  -H "Content-Type: application/json" \
  -d '{"id":1,"amount":500}'
```

Transfer funds:

```bash
curl -X POST http://localhost:8081/transfer \
  -H "Content-Type: application/json" \
  -d '{"id":1,"username":"jane","amount":100}'
```

## Data models

| Entity | Example fields |
|---|---|
| `User` | `id`, `username`, `password`, `email`, `name`, `role`, `balance` |
| `Transaction` | `id`, `userId`, `amount`, `currBalance`, `description`, `date` |
| `History` | `id`, `description`, `date` |

Usernames and email addresses are intended to be unique.

## Project structure

```text
VBS/
├── src/
│   ├── main/
│   │   ├── java/com/vbs/demo/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── models/
│   │   │   └── repositories/
│   │   └── resources/
│   │       ├── static/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Security note

This project is intended for learning and demonstration. Before using it with real accounts or financial data, implement password hashing and enforce authentication and authorization on the server.
