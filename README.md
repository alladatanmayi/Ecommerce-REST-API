# E-commerce REST API

A customer management REST API developed using **Java, Spring Boot and MySQL**. The application supports customer registration, email verification, login, password management and OTP-based password recovery.

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot
- **Database:** MySQL
- **ORM:** Spring Data JPA, Hibernate
- **Build Tool:** Maven
- **Security:** Spring Security Crypto (PasswordEncoder)
- **Email Integration:** Spring Boot Mail (JavaMailSender)

## Features

- **Customer Management:** Register, retrieve, update and delete customer accounts.
- **Email Verification:** Six-digit OTP-based email verification with a five-minute expiry.
- **Customer Login:** Authenticate customers using registered email and password.
- **Password Hashing:** Uses PasswordEncoder to hash passwords.
- **Password Management:** Update existing passwords.
- **Forgot Password:** Send OTPs to registered email addresses for password recovery.
- **OTP Verification:** Verify OTPs before allowing password resets.
- **Password Reset:** Reset forgotten passwords after successful OTP verification.
- **Email Notifications:** Automated emails for account verification and password recovery.
- **Duplicate Email Validation:** Prevents registration using an already registered email.
- **Exception Handling:** Custom exceptions for handling errors such as missing customers and duplicate emails.
- **Timestamp Tracking:** Maintains account creation, update, email verification and password update timestamps.

## REST API Endpoints

Base URL: `http://localhost:8082/customers`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/customers` | Retrieve all customers |
| GET | `/customers/{id}` | Retrieve customer by ID |
| POST | `/customers` | Register a new customer |
| PUT | `/customers/{id}` | Update customer details |
| DELETE | `/customers/{id}` | Delete a customer |
| PUT | `/customers/{customerId}/password` | Update customer password |
| PUT | `/customers/{customerId}/verify-otp` | Verify registration OTP |
| POST | `/customers/login` | Customer login |
| POST | `/customers/forgot-password/send-otp` | Send password recovery OTP |
| POST | `/customers/forgot-password/verify-otp` | Verify password recovery OTP |
| PUT | `/customers/forgot-password/reset` | Reset forgotten password |

## Project Structure

```text
Ecommerce-REST-API/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/group/rest_demo/
│   │   │       ├── controller/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── exception/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── .gitignore
```

## Setup and Installation

### 1. Clone the repository

```bash
git clone https://github.com/alladatanmayi/Ecommerce-REST-API.git
```

### 2. Configure the database

Create a MySQL database:

```sql
CREATE DATABASE ecommerce_db;
```

Make sure the `customers` table exists with columns matching the `Customer` entity, since Hibernate schema auto-generation is disabled.

### 3. Configure environment variables

Configure the following environment variables before running the application:

| Variable | Description |
|---|---|
| `DB_URL` | MySQL database connection URL |
| `DB_USERNAME` | MySQL username |
| `DB_PASSWORD` | MySQL password |
| `MAIL_USERNAME` | Gmail address used for email notifications |
| `MAIL_PASSWORD` | Gmail App Password |
| `MAIL_PORT` | SMTP port (587) |

The application has default values for the database URL and username.

**Note:** Never commit database passwords, Gmail App Passwords or other credentials to the repository.

### 4. Run the application

On Windows, use Maven Wrapper:

```bash
mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application starts at:

```text
http://localhost:8082
```

## Concepts Practiced

- REST API development
- Spring Boot architecture
- CRUD operations
- Spring Data JPA and Hibernate
- Object Relational Mapping (ORM)
- MySQL database integration
- Dependency Injection
- Password hashing and verification
- OTP generation and validation
- Email integration using JavaMailSender
- Custom exception handling
- Environment variable configuration
- HTTP methods and status codes

## Author

**Tanmayi Allada**

- GitHub: [alladatanmayi](https://github.com/alladatanmayi)
- LinkedIn: [Tanmayi Allada](https://www.linkedin.com/in/tanmayi-allada-/)
