# Bank Account Management System
---
A console-based banking application developed using Java to manage bank accounts and perform basic banking operations.

## Overview
---

The Bank Account Management System allows users to create bank accounts, deposit money, withdraw money, check account balances, transfer money between accounts and maintain transaction history.

The application uses **Core Java Concepts, Object-Oriented Programming, Java Collections, enumerations, exception handling, reusable input validation and file-base data persistence.**

This project focuses on implementing Core Java concepts through a practical real-world application.

## Features
---
- Create new bank accounts.
- Generate unique account numbers.
- Supports Savings and Current account types.
- Validate console input using reusable utility methods.
- Deposit money into bank accounts.
- Withdraw money from bank accounts.
- Check account balances.
- Transfer money between accounts.
- View accounts details.
- Maintain transaction history.
- Track sender and receiver information for money transfers. 
- Store account and transaction information in files.
- Load previously saved data when the application starts.
- Handle invalid input and banking-related exceptions. 

## Technologies Used
---
|   Technology      |   Purpose    |
|---                |---            |
| Java              | Application development |
| Java Enum | Define account and transaction types |
| Java Collections | Manage accounts and transactions |
| Exception Handling | Handling banking errors |
| Regular Expressions | Validate account holder names |
| File Handling | Persistent data storage |
| Java Date and Time API | Maintain transaction timestamps |
| BigDecimal | Accurate monetary calculation |
| Git | Version control |
| GitHub | Source code hosting |

## Concept Demonstrated
---
- Object-Oriented Programming (OOP)
- Encapsulation
- Abstraction
- Classes and Objects
- Constructor
- Object Relationship
- Java Enumerations
- ArrayList and Collection
- Map and HashMap
- Custom Exception Handling
- Exception Chaining
- Input Validation
- Regular Expressions
- Java File I/O
- Data Persistence
- BigDecimal
- Java Data and Time API
- Separation of Concerns

## Project Structure
---
```prototext
Bank-Account-Management-System/
│
├── src/  # Java source code
├── data/ # Accounts and transaction data
├── docs/ # Project documentation
├── .gitignore
└── README.md
```

## Application Architecture

The application follows a simple layered structure to separate responsibilities.

| Class | Responsibility |
|---|---|
| `Main` | Application entry point and menu management|
| `BankAccount` | Stores account information and manages account balance |
| `AccountType` | Defines available account types: SAVINGS and CURRENT |
| `Bank` | Manages multiple bank accounts and banking operations |
| `Transaction` | Represents and maintains transaction information |
| `TransactionType` | Define DEPOSIT, WITHDRAW and TRANSFER |
| `FileManager` | Handles account and transaction file operations |
| `InputUtil` | Provides reusable input reading and validation methods |
| `Custom Exceptions` | Handle banking-specific errors |

## OOP Concepts Planned

The application is designed to demonstrate the following Object-Oriented Programming concepts:

- **Encapsulation:** Uses private fields and controlled methods to protect account information and balance.
- **Abstraction:** Separates banking operations from their internal implementation details.
- **Inheritance:** Can be introduced for specialized account types if required by the design.
- **Polymorphism:** Can be demonstrated through method overriding for specialized account behavior.
- **Classes and Objects:** Represents banks, bank accounts and transactions as Java objects.
- **Constructors:** Initialize bank account and transaction objects.
- **Enumerations:** Predefined data types. 
- **Object Relationships:** Demonstrates relationships between Bank, BankAccount and Transaction objects.

## Validation and Error Handling
---
## Input Validation
- Account holder names must contain only English letters and single spaces between name parts.
- Account type must match one of the available enum values.
- Integer input must be positive.
- String input must not be empty.
- Decimal input must be a valid number.
- Invalid numeric input must be handled appropriately.

## Banking Validation
- Account numbers must be unique.
- Account numbers must exist before performing banking operations.
- Deposit amounts must be greater than zero.
- Withdrawal amounts must be greater than zero.
- Transfer amounts must be greater than zero.
- Withdrawal cannot exceed the available balance.
- Sender and receiver accounts must exist during transfers.
- An account cannot transfer money to itself.
- Failed transactions must not leave account balances partially updated.

## Documentation
---
Detailed project documentation:

- [Software Requirements Specification (SRS)](docs/requirements.md)
- [System Design Document (SDD)](docs/system-design.md)

## Getting Started
---
### Prerequisites

- Java Development Kit (JDK 22)
- IntelliJ IDEA or another Java IDE
- Git

### Installation

1. Clone the repository.
```bash
git clone https://github.com/Yogesh-Lilake/Java-Backend-Projects.git
```

2. Open the project in your Java IDE.
3. Configure the JDK.
4. Navigate to the Project

```bash
cd 01-core-java/Bank-Account-Management-System  
```
5. Run the `Main.java` file.

Alternatively, compile and run using the terminal:

```bash
javac -d out -sourcepath src src/com/studentmanagement/Main.java
java -cp out com.studentmanagement.Main
```

## Application Menu
---
The application will provide the following operations:

```text
==== BANK ACCOUNT MANAGEMENT SYSTEM ====
1. Create Account
2. Deposit Money
3. Withdraw Money
4. Check Account Balance
5. Transfer Money
6. View Account Details
7. View Transaction History
8. Exit
========================================
Enter your choice:
```

## Data Storage
---
The application will use Java File Handling to maintain persistent data.

| File        | Purpose       |
|---          |---            |
| accounts.txt | Stores bank account information |
| transactions.txt  | Stores transaction history |

### **The application will support:**
- Saving new account information.
- Updating account balances.
- Recording successful transactions.
- Loading previously saved account information.
- Retrieving transaction history after application restart.

## Learning Outcomes
---
Through this project, I aim to develop practical knowledge of:
- Designing Java applications using OOP principles.
- Implementing encapsulation and object relationships.
- Using enums to define predefined application values.
- Managing multiple objects using Java Collections.
- Validating user input using reusable utility methods.
- Using regular expressions for input validation
- Developing banking operations with business validations.
- Creating and handling custom exceptions.
- Understanding exception chaining.
- Working with Java File I/O.
- Implementing persistent data storage.
- Using BigDecimal for accurate monetary calculations.
- Working with Java Date and Time API.
- Organizing Java applications using modular packages.
- Applying Git and GitHub for version control.


## Future Improvements
---
The following features may be introduced in future versions:

- [ ] MySQL database integration.
- [ ] Spring Boot REST API development.
- [ ] User authentication and authorization.
- [ ] Role-based access control.
- [ ] JUnit 5 automated testing.
- [ ] Mockito-based unit testing.
- [ ] Database transaction management.
- [ ] GUI or web-based banking dashboard.
- [ ] Docker-based application deployment.
- [ ] GitHub Actions CI/CD integration.

## Author
**Yogesh Lilake**

Java Backend Developer | MCA Student

---

*Part of the Java Backend Projects learning repository.*