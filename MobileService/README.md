# Mobile Service Management System

A Core Java application developed as part of an Infosys training assignment to simulate a mobile service center. The project demonstrates Object-Oriented Programming principles, layered architecture, exception handling, validation, logging, and unit testing using Java and Maven.

---

## Features

- Register a mobile service request
- Validate customer and device details
- Calculate service charges based on reported issues
- Generate service reports
- Custom exception handling
- Logging using Log4j2
- Unit testing using JUnit 5
- Maven project structure

---

## Technologies Used

- Java 21
- Maven
- JUnit 5
- Log4j2
- Eclipse IDE

---

## Project Structure

```
MobileService
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.infy
│   │   │       ├── dao
│   │   │       ├── exception
│   │   │       ├── model
│   │   │       ├── service
│   │   │       ├── userinterface
│   │   │       └── validator
│   │   │
│   │   └── resources
│   │       ├── configuration.properties
│   │       └── log4j2.properties
│   │
│   └── test
│       └── java
│           └── com.infy.test
│
├── pom.xml
└── README.md
```

---

## Design Overview

The application follows a layered architecture:

```
User Interface
       │
       ▼
Service Layer
       │
       ▼
Validation Layer
       │
       ▼
DAO Layer
```

Each layer has a single responsibility, improving maintainability and readability.

---

## OOP Concepts Demonstrated

- Encapsulation
- Abstraction
- Interfaces
- Polymorphism
- Layered Architecture
- Exception Handling

---

## Validation Rules

The application validates:

- Mobile brand
- Customer name
- Contact number
- IMEI number
- Service issues

Invalid inputs result in custom exceptions.

---

## Business Logic

The estimated service cost is calculated based on the selected issues.

| Issue | Cost |
|-------|------|
| Battery | 10 |
| Camera | 5 |
| Screen | 15 |

---

## Logging

- Log4j2 is used for application logging.
- Service layer catches, logs, and rethrows custom exceptions.

---

## Testing

JUnit 5 test cases are included for validating service functionality and exception handling.

---

## Learning Outcomes

This project helped me practice:

- Core Java
- Object-Oriented Programming
- Collections
- Java Streams
- Lambda Expressions
- Custom Exceptions
- Maven
- Log4j2
- JUnit 5
- Layered Architecture

---

## Note

This project was completed as part of an Infosys Java training assignment. The implementation included in this repository represents my own work. Internal verification utilities and generated artifacts from the training environment have been intentionally excluded.