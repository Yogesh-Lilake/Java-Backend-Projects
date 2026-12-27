# Software Requirements Specification (SRS)
## Bank Account Management System

## 1. Introduction

### 1.1 Purpose

The purpose of this project is to develop a console-based Bank Account Management System using Java. The application will allow users to manage bank accounts and perform basic banking operations such as deposits, withdrawals, balance inquiries, and money transfers.

The project is designed to demonstrate practical Core Java concepts, Object-Oriented Programming, exception handling, collections, and file handling.

### 1.2 Project Scope

The system will provide the following functionality:

- Create and manage bank accounts.
- Generate unique account numbers.
- Deposit and withdraw money.
- Check account balances.
- Transfer money between accounts.
- View account details.
- Maintain transaction history.
- Store account and transaction information in files.
- Load previously saved information when the application starts.

### 1.3 Intended Users

- Bank account holders using the console application.
- Developers learning Java and backend application development.

---

## 2. Functional Requirements

### FR-01: Create Bank Account

The system shall allow users to create a new bank account.

Requirements:
- Accept account holder name.
- Accept account type (such as SAVINGS or CURRENT).
- Generate a unique account number.
- Initialize the account balance according to the account-opening rules.
- Prevent duplicate account numbers.
- Save the account information to a file.

### FR-02: Deposit Money

The system shall allow users to deposit money into an existing account.

Requirements:
- Accept the account number.
- Accept the deposit amount.
- Verify that the account exists.
- Validate that the amount is greater than zero.
- Update the account balance.
- Record the successful deposit in transaction history.
- Save the updated account and transaction information.

### FR-03: Withdraw Money

The system shall allow users to withdraw money from an existing account.

Requirements:
- Accept the account number.
- Accept the withdrawal amount.
- Verify that the account exists.
- Validate that the amount is greater than zero.
- Check whether sufficient balance is available.
- Update the account balance.
- Record the successful withdrawal in transaction history.
- Save the updated information.

### FR-04: Check Account Balance

The system shall allow users to check their account balance.

Requirements:
- Accept an account number.
- Verify that the account exists.
- Display the current account balance.

### FR-05: Transfer Money

The system shall allow users to transfer money between two existing bank accounts.

Requirements:
- Accept the sender's account number.
- Accept the receiver's account number.
- Accept the transfer amount.
- Verify that both accounts exist.
- Prevent transfers to the same account.
- Validate that the transfer amount is greater than zero.
- Verify that the sender has sufficient balance.
- Deduct the amount from the sender's account.
- Add the amount to the receiver's account.
- Record the transfer with both sender and receiver account numbers.
- Save the updated account balances and transaction information.

Both account balance updates must be treated as one logical operation. A failed transfer must not leave only one account updated.

### FR-06: Maintain Transaction History

The system shall maintain a history of successful banking operations.

Each transaction shall contain:

| Field | Description |
|---|---|
| Transaction ID | Unique identifier for the transaction |
| Transaction Type | DEPOSIT, WITHDRAWAL, or TRANSFER |
| From Account Number | Sender's account number, when applicable |
| To Account Number | Receiver's account number, when applicable |
| Amount | Transaction amount |
| Timestamp | Date and time of the transaction |
| Description | Additional transaction information |

Transaction history requirements:

- Generate a unique transaction ID for every successful transaction.
- Store sender and receiver account numbers for transfers.
- Store the relevant account number for deposits and withdrawals.
- Allow users to view their account transaction history.
- Show incoming and outgoing transfers in the appropriate account histories.
- Retrieve transaction history from the saved file after application restart.
- Do not record failed transactions as successful transactions.

**Important:** A transfer shall be stored as one transaction record containing both account numbers. The same record shall be displayed in both accounts' transaction histories.

### FR-07: View Account Details

The system shall allow users to view account information.

Requirements:
- Accept an account number.
- Verify that the account exists.
- Display account number, account holder name, account type, and current balance.

### FR-08: File-Based Data Persistence

The system shall store account and transaction information using Java File I/O.

Requirements:
- Store account information in `accounts.txt`.
- Store transaction information in `transactions.txt`.
- Load existing account information when the application starts.
- Load existing transaction history when the application starts.
- Save changes after successful banking operations.
- Handle missing or corrupted data files appropriately.
- Avoid losing existing records when saving new information.

---

## 3. Non-Functional Requirements

### NFR-01: Accuracy
- Use `BigDecimal` for monetary calculations.
- Ensure correct balance updates.
- Avoid negative account balances.

### NFR-02: Reliability
- Prevent invalid banking operations.
- Ensure failed transactions do not change account balances.
- Maintain consistency when transferring money.

### NFR-03: Maintainability
- Follow a modular package structure.
- Separate presentation, business logic, models, and file handling.
- Use meaningful class and method names.

### NFR-04: Data Persistence
- Preserve account and transaction information between application executions.

### NFR-05: Encapsulation
- Keep account data private.
- Allow balance changes only through validated operations.

---

## 4. Business Rules

1. Every bank account must have a unique account number.
2. Account holder names must not be empty.
3. Account type must be valid.
4. Deposit amounts must be greater than zero.
5. Withdrawal amounts must be greater than zero.
6. Transfer amounts must be greater than zero.
7. Withdrawals must not exceed the available balance.
8. Transfers must not exceed the sender's available balance.
9. Both sender and receiver accounts must exist.
10. An account cannot transfer money to itself.
11. A failed transaction must not change account balances.
12. Only successful transactions should be recorded as completed transactions.
13. Every transaction must have a unique transaction ID.
14. A transfer must identify both the sender and receiver.
15. Account balances must never become negative.

---

## 5. Exception Handling Requirements

The application shall handle errors using appropriate custom exceptions.

| Exception | Purpose |
|---|---|
| `AccountNotFoundException` | Account does not exist |
| `InvalidAmountException` | Amount is zero, negative, or otherwise invalid |
| `InsufficientBalanceException` | Insufficient balance for withdrawal or transfer |
| `InvalidTransferException` | Invalid transfer operation, such as transferring to the same account |
| `DuplicateAccountException` | Account number already exists |

The application shall also handle invalid console input and file-related errors.

---

## 6. Data Storage Requirements

The application will use two text files for persistent storage.

### 6.1 accounts.txt

Stores bank account information.

Example:

```text
1001,Yogesh,SAVINGS,5000.00
1002,Rahul,CURRENT,3000.00
```

### 6.2 transactions.txt

Stores successful banking transactions.

Example:

```text
T001,DEPOSIT,,1001,5000.00,2026-12-27T10:30:00,Initial deposit
T002,TRANSFER,1001,1002,2000.00,2026-12-27T11:00:00,Money transfer
T003,WITHDRAWAL,1002,,500.00,2026-12-27T11:30:00,Cash withdrawal
```

For deposits, the sender account number is empty. For withdrawals, the receiver account number is empty.

For transfers, both account numbers are stored in the same record.

---

## 7. Project Limitations and Out of Scope

The initial version will not include:

- Graphical user interface.
- Online banking or internet connectivity.
- User login and authentication.
- Payment gateway integration.
- MySQL database integration.
- ATM functionality.
- Loan management.
- Interest calculation.

These features may be considered for future versions.

---

## 8. Future Enhancements

- Integrate MySQL for database storage.
- Convert the application into a Spring Boot REST API.
- Implement user authentication and authorization.
- Add role-based access control.
- Implement JUnit 5 unit testing.
- Implement Mockito for service-layer testing.
- Use database transactions for reliable money transfers.
- Add a web-based banking dashboard.
- Explore Docker for application deployment.

---

## 9. Conclusion

The Bank Account Management System will provide practical experience in developing a modular Java application with account management, banking operations, transaction tracking, exception handling, and file-based persistence.

The project will serve as a foundation for future backend development using Spring Boot and database technologies.