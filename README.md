# Banking-Project-Transaction-MicroService
## 📌 Project Overview
Transaction Microservice is a core component of an **Enterprise Banking Management Platform** developed using Spring Boot and Microservices Architecture.

It is responsible for managing financial transactions between bank accounts, including deposits, withdrawals, fund transfers, transaction history, and transaction status tracking.

The service follows a layered architecture using Spring Boot, Spring Data JPA, Hibernate, MySQL, Apache Kafka, RESTful APIs, DTOs, validation, and centralized exception handling.

Apache Kafka is integrated to enable asynchronous communication with other microservices, supporting event-driven transaction processing and downstream operations such as notifications and audit logging.

## 🚀 Features

- Deposit money into bank accounts.
- Withdraw money from bank accounts.
- Transfer funds between bank accounts.
- Retrieve transaction details using Transaction ID.
- View transaction history.
- Retrieve transactions based on Account ID.
- Track transaction status (SUCCESS / FAILED / PENDING).
- Support different transaction types (DEPOSIT / WITHDRAWAL / TRANSFER).
- Pagination and sorting support.
- Search and filter transaction records.
- Request validation using Jakarta Validation.
- Centralized exception handling.
- Standardized API responses.
- Automatic transaction timestamps.
- Kafka-based asynchronous event publishing.
- Integration with other banking microservices.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| MySQL | Relational Database |
| Apache Kafka | Event-Driven Communication |
| Spring Kafka | Kafka Integration |
| Maven | Build and Dependency Management |
| REST API | Service Communication |
| Jakarta Validation | Request Validation |
| Lombok | Boilerplate Code Reduction |
| Postman | API Testing |
| IntelliJ IDEA | Development Environment |
| Git & GitHub | Version Control |

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
Transaction-MicroService
          |
          v
      Controller
          |
          v
        Service
          |
          v
      ServiceImpl
          |
          v
      Repository
          |
          v
         MySQL

          |
          v
      Kafka Producer
          |
          v
       Kafka Topic
          |
     -------------
     |           |
     v           v
Notification   Audit
  Service      Service
```

## 📂 Package Structure

```text
com.hasan
    |
    |-- controller
    |-- DTO
    |-- entity
    |-- repository
    |-- service
    |-- service.impl
    |-- exception
    |-- config
    |-- producer
    |-- consumer
    |-- TransactionServiceApplication.java
```

*Note: The package structure represents the logical organization of the application. Adjust it according to your actual project.*

## 🗄️ Database Configuration

The application uses MySQL as its primary database for storing transaction records.

Configure the following properties in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/transaction_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Note:** Replace the database username, password, and database name according to your local configuration.

## 📨 Apache Kafka Integration

Apache Kafka is integrated to support asynchronous communication between banking microservices.

### Event Flow

```text
Transaction Service
        |
        v
   Kafka Producer
        |
        v
    Kafka Topic
        |
        |-------------------
        |                  |
        v                  v
Notification Service   Audit Service
        |                  |
        v                  v
  Notifications       Audit Records
```

### Kafka Events

Examples of transaction events:

- MONEY_DEPOSITED
- MONEY_WITHDRAWN
- MONEY_TRANSFERRED
- TRANSACTION_SUCCESSFUL
- TRANSACTION_FAILED

Kafka helps decouple transaction processing from downstream notification and audit operations.

## ⚙️ Prerequisites

Before running the application, ensure the following are installed:

- JDK 17 or above
- Maven
- MySQL Server
- Apache Kafka
- IntelliJ IDEA / Eclipse
- Postman (for API testing)

## ▶️ How to Run the Project

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Navigate to the Project Directory

```bash
cd Banking-Project-Transaction-MicroService
```

### Step 3: Create the MySQL Database

```sql
CREATE DATABASE transaction_db;
```

### Step 4: Configure Database Credentials

Update your MySQL credentials in `application.properties`.

### Step 5: Start Apache Kafka

Ensure your Kafka broker is running and the configured Kafka bootstrap server is accessible.

### Step 6: Build the Application

```bash
mvn clean install
```

### Step 7: Run the Application

```bash
mvn spring-boot:run
```

The Transaction Microservice will start on the configured application port.

## 🔗 API Functionalities

| HTTP Method | Functionality |
|---|---|
| POST | Deposit Money |
| POST | Withdraw Money |
| POST | Transfer Funds |
| GET | Get Transaction By ID |
| GET | Get All Transactions |
| GET | Get Transactions By Account ID |
| GET | Get Transaction History |
| GET | Search Transactions |
| GET | Pagination and Sorting |

*Note: Update the endpoint paths according to your actual controller mappings.*

## 🧪 API Testing

All REST APIs can be tested using Postman.

Test the following scenarios:

- Depositing money into an account.
- Withdrawing money from an account.
- Transferring funds between accounts.
- Retrieving transaction details.
- Viewing account transaction history.
- Validating insufficient balance scenarios.
- Handling invalid transaction requests.
- Testing pagination and sorting.
- Verifying Kafka event publishing.
- Verifying notification and audit event consumption.

## ⚠️ Exception Handling

The application implements centralized exception handling to manage application errors consistently.

Examples:

- TransactionNotFoundException
- InsufficientBalanceException
- InvalidTransactionException
- ResourceNotFoundException
- BusinessException
- MethodArgumentNotValidException
- GlobalExceptionHandler

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing banking microservices using Spring Boot.
- Implementing deposit, withdrawal, and fund transfer operations.
- Integrating MySQL using Spring Data JPA and Hibernate.
- Implementing RESTful APIs.
- Working with DTOs and layered architecture.
- Implementing validation and centralized exception handling.
- Developing pagination, sorting, and search functionality.
- Integrating Apache Kafka for asynchronous communication.
- Implementing event-driven communication between microservices.
- Understanding transaction processing and banking business workflows.
- Managing source code using Git and GitHub.

## 👨‍💻 Developer

**Mohd Hasan**

Java Backend Developer | Spring Boot | Microservices | MySQL | Apache Kafka

GitHub: [Your GitHub Profile](https://github.com/)

---

⭐ If you find this project useful, feel free to star the repository!
