# Banking Management System - REST API Backend

A secure, robust Core Banking REST API backend developed using **Spring Boot**, **Spring Data JPA**, **Spring Security**, and **MySQL**.

---

## 🚀 Features

- **Customer & Account Management:**
  - Create new customer bank accounts with automated cascade persistence.
  - Retrieve details for all accounts or a specific account by ID.
- **Transaction Processing:**
  - **Deposit:** Add funds to an existing account and automatically record transaction history.
  - **Withdrawal:** Validate available balance before debiting to prevent overdrafts.
- **Audit Logging:**
  - Real-time immutable transaction history capturing transaction type (`DEPOSIT`, `WITHDRAW`), amount, and timestamp (`LocalDateTime`).
- **Security & Access Control:**
  - Secured endpoints using **Spring Security** with HTTP Basic Authentication and Role-Based Access Control (`ADMIN` role).
  - CSRF configuration tailored for REST API architecture.

---

## 🛠️ Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 4 / 3.x
- **Modules:**
  - Spring Web MVC (RESTful API Development)
  - Spring Data JPA (Data Persistence & ORM)
  - Spring Security (Authentication & Authorization)
- **Database:** MySQL
- **Build Tool:** Apache Maven

---

## 📁 Project Architecture

The project follows the standard multi-layered Spring architecture:

```text
com.example.demowithbank
├── controller/        # REST Endpoints (AccountController)
├── service/           # Business Logic & Transaction Handling (AccountService)
├── dao/               # JPA Repositories (AccountRepo, CustomerRepo, TransactionRepo)
├── entity/            # Hibernate Data Models (Account, Customer, Transaction)
└── security/          # Security Configuration (SecurityConfig)
```

---

## 🗄️ Database Relationships

- **Account $\leftrightarrow$ Customer:** `@OneToOne(cascade = CascadeType.ALL)` — Each account is linked to customer contact details (Name, Email, Mobile).
- **Transaction $\leftrightarrow$ Account:** `@ManyToOne` — Each account can have multiple transaction records.

---

## 🔌 API Endpoints

All endpoints require HTTP Basic Authentication (`admin` / `admin123`).

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/addaccount` | Create a new bank account with customer details |
| `GET` | `/viewall` | Retrieve all registered bank accounts |
| `GET` | `/particularAC/{id}` | Fetch account details by Account ID |
| `PUT` | `/depositamount/{id}/{amount}` | Deposit funds into an account |
| `PUT` | `/withdrawamount/{id}/{amount}` | Withdraw funds from an account (with balance check) |

---

## ⚙️ Configuration & Setup

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd demowithbank
   ```

2. **Configure MySQL Database:**
   Update your database credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/bank
   spring.datasource.username=<your-username>
   spring.datasource.password=<your-password>
   ```

3. **Build & Run:**
   ```bash
   ./mvnw clean spring-boot:run
   ```
