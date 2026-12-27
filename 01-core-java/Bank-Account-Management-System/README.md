# Bank Account Management System
---
A console-based banking application developed using Java to manage bank accounts and perform basic banking operations.

## Overview
---

The Bank Account Management System allows users to create bank accounts, deposit money, withdraw money, check account balances, transfer money between accounts and maintain transaction history.

This project focuses on implementing Core Java concepts through a practical real-world application.

## Features
---
- Create new bank accounts.
- Generate unique account numbers.
- Deposit money into bank accounts.
- Withdraw money from bank accounts.
- Check account balances.
- Transfer money between accounts.
- View accounts details.
- Maintain transaction history.
- Store account and transaction information in files.
- Load previously saved data when the application starts.

## Technologies Used
---
|   Technology      |   Purpose    |
|---                |---            |
| Java              | Application development |
| Exception Handling | Handling banking errors |
| File Handling | Persistent data storage |
| BigDecimal | Accurate monetary calculation |
| Git | Version control |
| GitHub | Source code hosting |

## Concept Demonstrated
---
- Object-Oriented Programming (OOP)
- Encapsulation
- Classes and Objects
- Constructor
- Object Relationship
- ArrayList and Collection
- Custom Exception Handling
- Java File I/O
- Data Persistence
- Java Data and Time API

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
| `Bank` | Manages multiple bank accounts and banking operations |
| `Transaction` | Represents and maintains transaction information |
| `FileManager` | Handles account and transaction file operations |
| `Custom Exceptions` | Handle banking-specific errors |

## OOP Concepts Planned

The application is designed to demonstrate the following Object-Oriented Programming concepts:

- **Encapsulation:** Uses private fields and controlled methods to protect account information and balance.
- **Abstraction:** Separates banking operations from their internal implementation details.
- **Inheritance:** Can be introduced for specialized account types if required by the design.
- **Polymorphism:** Can be demonstrated through method overriding for specialized account behavior.
- **Classes and Objects:** Represents banks, bank accounts and transactions as Java objects.
- **Constructors:** Initialize bank account and transaction objects.
- **Object Relationships:** Demonstrates relationships between Bank, BankAccount and Transaction objects.

## Validation and Error Handling
---
- The application is planned to implement the following validations:
- Account numbers must be unique.
- Account holder names cannot be empty.
- Account type must be valid.
- Deposit amounts must be greater than zero.
- Withdrawal amounts must be greater than zero.
- Withdrawal cannot exceed the available balance.
- Source and destination accounts must exist during transfers.
- An account cannot transfer money to itself.
- Invalid numeric input must be handled appropriately.
- File-related errors must be handled safely.
- Failed transactions must not modify account balances.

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
- Through this project, I aim to develop practical knowledge of:
- Designing Java applications using OOP principles.
- Implementing encapsulation and object relationships.
- Managing multiple objects using Java Collections.
- Developing banking operations with business validations.
- Creating and handling custom exceptions.
- Working with Java File I/O.
- Implementing persistent data storage.
- Using BigDecimal for accurate monetary calculations.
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

## Author
**Yogesh Lilake**

Java Backend Developer | MCA Student

---

*Part of the Java Backend Projects learning repository.*