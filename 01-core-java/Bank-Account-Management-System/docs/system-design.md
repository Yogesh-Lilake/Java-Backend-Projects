# System Design Document
## Bank Account Management System

## 1. Introduction

The Bank Account Management System is a console-based Java application designed to perform basic banking operations.

The application will follow a modular design by separating presentation, business logic, data models, exception handling, input validation and file storage.

The system will use Java Collections to manage accounts in memory and Java File I/O to persist account and transaction information.

The project also uses enumerations for account types and transaction types, along with reusable input utility methods to validate user input.

---

## 2. System Architecture

The application will follow a simple layered architecture.

### 2.1 Architecture Overview

```text
                  User
                   |
                   v
          +----------------+
          |     Main       |
          |  Presentation  |
          +----------------+
                   |
             +-----+------+
             |            |
             v            v
      +-------------+  +-------------+
      |  InputUtil  |  |    Bank     |
      | Input       |  |  Business   |
      | Validation  |  |   Logic     |
      +-------------+  +-------------+
                            |
                  +---------+---------+
                  |         |         |
                  v         v         v
             +---------+ +---------+ +------------+
             |  Bank   | |Transaction| |FileManager|
             | Account | |   Model   | |Data Storage|
             +---------+ +---------+ +------------+
                  |         |
                  +----+----+
                       |
                       v
              +-------------------+
              |    File Storage   |
              |                   |
              | accounts.txt      |
              | transactions.txt  |
              +-------------------+
```

### 2.2 Architecture Responsibilities

| Layer | Responsibility |
|---|---|
| Presentation | Accept user input and display results |
| Service | Implement banking operations and business rules |
| Model | Represent bank accounts, accounts types, transactions and transactions types |
| Util | Provide reusable input reading and validation methods, and Handle file reading and writing |
| Exception | Represent application-specific errors |

---

## 3. Project Package Structure

```prototext
Bank-Account-Management-System/
│
├── src/
│   └── com/bank/
│       │
│       ├── Main.java
│       │
│       ├── model/
│       │   ├── BankAccount.java
│       │   ├── AccountType.java
│       │   ├── Transaction.java
│       │   └── TransactionType.java    
│       │
│       ├── service/
│       │   └── Bank.java
│       │
│       ├── exception/
│       │   ├── AccountNotFoundException.java
│       │   ├── InvalidAmountException.java
│       │   ├── InsufficientBalanceException.java
│       │   ├── InvalidTransferException.java
│       │   ├── InvalidNameException.java.java
│       │   └── DuplicateAccountException.java
│       │
│       └── util/
│           ├── InputUtil.java
│           └── FileManager.java
│
├── data/
│   ├── accounts.txt
│   └── transactions.txt
│
├── docs/
│   ├── requirements.md
│   └── system-design.md
│
├── .gitignore
└── README.md
```

The `data` files will be created or initialized by the application when required. They do not need to contain records before the first run.

---

## 4. Class Design

### 4.1 Main.java

**Package:** `com.bank`

**Responsibility:**

Acts as the entry point of the application and handles interaction with the user.

Expected responsibilities:

- Display the banking menu.
- Accept user input through InputUtil.
- Call appropriate methods from the `Bank` service.
- Display account and transaction information.
- Handle user-facing exceptions.
- Allow users to exit the application.

Main should not contain the core banking business logic.

### 4.2 BankAccount.java

**Package:** `com.bank.model`

**Responsibility:**

Represents an individual bank account.

**Attributes:**

| Attribute | Data Type | Description |
|---|---|---|
| accountNumber | String | Unique account identifier |
| accountHolderName | String | Account holder's name |
| accountType | String or Enum | Account type |
| balance | BigDecimal | Current account balance |

**Expected methods:**

- Get account details.
- Get current balance.
- Deposit money through a controlled operation.
- Withdraw money through a controlled operation.

The balance should remain private. It must not be modified directly by unrelated classes.

### 4.3 TransactionType.java

Define the available types of bank accounts using a Java enum.

**Enum constants**

```text
public enum AccountType {
    SAVINGS,
    CURRENT
}
```

**Purpose:**
- Restricts account types to predefined values.
- Prevents arbitrary account type strings from being stored.
- Improves type safety.
- Makes account type validation easier.

The AccountType enum is used by BankAccount to identify the type of account.

### 4.4 Transaction.java

**Package:** `com.bank.model`

**Responsibility:**

Represents a successful banking transaction.

**Attributes:**

| Attribute | Data Type | Description |
|---|---|---|
| transactionId | String | Unique transaction identifier |
| transactionType | Enum or String | DEPOSIT, WITHDRAWAL, TRANSFER |
| fromAccountNumber | String | Sender's account number, if applicable |
| toAccountNumber | String | Receiver's account number, if applicable |
| amount | BigDecimal | Transaction amount |
| timestamp | LocalDateTime | Date and time of transaction |
| description | String | Transaction description |

**Expected methods:**

- Get transaction details.
- Provide a readable transaction representation.
- Retrieve sender and receiver information.

**Important design decision:**

A money transfer will be represented by one `Transaction` object.

For example:

```text
T001,TRANSFER,1001,1002,2000.00,2026-12-27T10:30:00,Money transfer
```

This single record identifies:

- Sender: Account 1001
- Receiver: Account 1002
- Amount: ₹2,000
- Transaction ID: T001

When account 1001 views its history, the transaction appears as an outgoing transfer.

When account 1002 views its history, the same transaction appears as an incoming transfer.

The system should not create two separate transaction records for the same transfer.

### 4.5 TransactionType.java

Define the available types of transactions using a Java enum.

**Enum constants**

```text
public enum TransactionType {
    DEPOSIT,
    WITHDRAW,
    TRANSFER
}
```

**Purpose:**
- Restricts transaction types to predefined values.
- Avoids inconsistent transaction type strings.
- Improves type safety.
- Makes transaction type validation easier.

The AccountType enum is used by BankAccount to identify the type of account.

### 4.6 Bank.java

**Package:** `com.bank.service`

**Responsibility:**

Contains the main banking business logic and manages accounts and transactions.

**Expected data structures:**

- `Map<String, BankAccount>` to manage accounts using account numbers as keys.
- `List<Transaction>` to maintain transaction records.

**Expected properties:**
- `FileManager fileManager` create object without initialize.
- `nextAccountNumber` to generate next account number.

**Expected methods:**

- `createAccount()`
- `findAccount()`
- `deposit()`
- `withdraw()`
- `transfer()`
- `checkBalance()`
- `getAccountDetails()`
- `getTransactionHistory()`

**Transfer operation responsibilities:**

1. Find the sender's account.
2. Find the receiver's account.
3. Validate that the accounts are different.
4. Validate the transfer amount.
5. Check the sender's available balance.
6. Deduct money from the sender.
7. Add money to the receiver.
8. Create one transaction record containing both account numbers.
9. Persist the updated account and transaction information.

The operation should be designed so that a failed transfer does not leave only one account updated. Persistence failures must also be considered before treating a transfer as successfully completed.

### 4.7 InputUtil.java

**Package:** `com.bank.util`

**Responsibility:**

Provides reusable methods for reading anf validating console input.

The InputUtil class reduces repeated input-handling code in Main and keeps user input validation separate from banking business logic.

**Expected methods:**

| Methods | Responsibility |
|---       |---            |
| `readInteger()` | Reads a positive and handles invalid numeric input |
| `readString()` | Reads a non-empty string |
| `readAccountType()` | Displays available account types and validates the entered type |
| `readBigDecimal()` | Reads a decimal number and handles invalid numeric input |
| `readName()` | Reads an account holder name and validates its format |
| `nameValidation()` | Checks whether a name matches the required regular expression |

**Name validation rule:**
```text
String nameRegex = "^[A-Za-z]+( [A-Za-z]+)*$";
```

This regular expression allows:
- English letters.
- Multiple name parts separated by a single space.
- No leading or trailing spaces after trimming.

**Example**
| Input | Result|
|---       |---            |
| `Yogesh` | Valid |
| `Yogesh Lilake` | Valid |
| `Yogesh Dinesh Lilake` | Valid |
| `Yogesh123` | Invalid |
| `Yogesh@` | Invalid |
| `Yogesh  Lilake` | Invalid |
| `12345` | Invalid |
| `^%$%&^%&` | Invalid |

**Input validation considerations:**
- Integer input must be positive.
- String input must not be empty.
- Account type must match a predefined `enum` value.
- Decimal input must be a valid `BigDecimal`.
- Account holder name must match the specified regular expression.

### 4.8 FileManager.java

**Package:** `com.bank.util`

**Responsibility:**

Handles persistent storage using Java File I/O.

**Expected methods:**

- Load accounts from `accounts.txt`.
- Save accounts to `accounts.txt`.
- Load transactions from `transactions.txt`.
- Save transactions to `transactions.txt`.

**Data files:**

```text
data/
├── accounts.txt
└── transactions.txt
```

The `FileManager` should be responsible for file operations rather than implementing banking business rules.

### 4.9 Custom Exception Classes

**Package:** `com.bank.exception`

The application will use custom exceptions to represent specific banking errors.

| Exception | Responsibility |
|---|---|
| `AccountNotFoundException` | Account number does not exist |
| `InvalidAmountException` | Amount is invalid |
| `InsufficientBalanceException` | Available balance is insufficient |
| `InvalidTransferException` | Transfer operation is invalid |
| `DuplicateAccountException` | Account number already exists |
| `InvalidNameException` | Account holder name does not satisfy validation rules |

These exceptions will help separate error handling from normal banking operations.

---

## 5. Object Relationships

The application will use the following object relationships.

### 5.1 Bank and BankAccount

**Relationship:** One-to-Many

One `Bank` object manages multiple `BankAccount` objects.

```text
          Bank
           |
     manages multiple
           |
     +-----+-----+
     |     |     |
    A1    A2    A3
```

### 5.2 BankAccount and AccountType

**Relationship:** Has-a association

Each `BankAccount` has one `AccountType` value.

For example, an account can be a SAVINGS account or a CURRENT account.

### 5.3 Transaction and TransactionType

**Relationship:** Has-a association

Each `Transaction` has one `TransactionType` value.

For example, DEPOSIT, WITHDRAW, or TRANSFER.

### 5.4 BankAccount and Transaction

**Relationship:** One-to-Many (logical relationship)

One account can be associated with multiple transactions.

A transaction can involve one account for a deposit or withdrawal, or two accounts for a transfer.

The application will maintain transactions centrally and retrieve the relevant history using account numbers.

```text
Account 1001
     |
     +---- Deposit
     |
     +---- Withdrawal
     |
     +---- Transfer to 1002
```

### 5.5 Main and Bank

**Relationship:** Dependency

The `Main` class uses the `Bank` service to perform banking operations.

### 5.6 Main and InputUtil

**Relationship:** Dependency

The `Main` class uses `InputUtil` to read and validate console input.

### 5.7 Bank and FileManager

**Relationship:** Dependency

The `Bank` service uses `FileManager` to load and save application data.

### 5.8 Bank and Transaction

**Relationship:** One-to-Many

The `Bank` service maintains a collection of transaction records.

---

## 6. Data Storage Design

The application will use two text files for data persistence.

### 6.1 Account Storage

**File:** `accounts.txt`

**Format:**

```text
accountNumber,accountHolderName,accountType,balance
```

**Example:**

```text
1001,Yogesh,SAVINGS,5000.00
1002,Rahul,CURRENT,3000.00
1003,Amit,SAVINGS,8000.00
```

**Storage implementation:**

- The current file implementation Base64-encodes account numbers and account holder names before writing records.
- Therefore, the physical file representation differs from the logical examples above.
- The application decodes these fields when loading account records.
- Base64 is an encoding format, not encryption, and must not be treated as a security mechanism.


### 6.2 Transaction Storage

**File:** `transactions.txt`

**Format:**

```text
transactionId,transactionType,fromAccountNumber,toAccountNumber,amount,timestamp,description
```

**Example:**

```text
T001,DEPOSIT,,1001,5000.00,2026-12-27T10:30:00,Initial deposit
T002,TRANSFER,1001,1002,2000.00,2026-12-27T11:00:00,Money transfer
T003,WITHDRAWAL,1002,,500.00,2026-12-27T11:30:00,Cash withdrawal
```

**Field interpretation:**

- DEPOSIT: `toAccountNumber` identifies the account receiving the deposit.
- WITHDRAWAL: `fromAccountNumber` identifies the account making the withdrawal.
- TRANSFER: Both fields identify the sender and receiver.

The examples use empty fields where an account number is not applicable.

**Storage considerations:**

- Load existing records when the application starts.
- Save updates after successful operations.
- Preserve existing records when adding new records.
- Handle missing and invalid files.
- Use a consistent serialization and parsing strategy.
- Handle fields containing delimiters using a suitable encoding or escaping strategy.

Since fields such as descriptions may contain commas, a proper escaping or serialization strategy must be used rather than relying on a simple comma split.

---

## 7. Application Data Flow

### 7.1 Create Account

```text
User
 |
 v
Main
 |
 v
InputUtil
 |
 v
Read and validate account details
 |
 v
Bank.createAccount()
 |
 v
Validate account details
 |
 v
Generate unique account number
 |
 v
Create BankAccount object
 |
 v
Store account in collection
 |
 v
FileManager saves account
 |
 v
Display success message
```

### 7.2 Deposit Money

```text
User
 |
 v
Main
 |
 v
InputUtil
 |
 v
Read account number and amount
 |
 v
Bank.deposit()
 |
 v
Find account
 |
 v
Validate amount
 |
 v
Update balance
 |
 v
Create Transaction record
 |
 v
Save account and transaction
 |
 v
Display success message
```

### 7.3 Withdraw Money

```text
User
 |
 v
Main
 |
 v
InputUtil
 |
 v
Read account number and amount
 |
 v
Bank.withdraw()
 |
 v
Find account
 |
 v
Validate amount
 |
 v
Check available balance
 |
 v
Update balance
 |
 v
Create Transaction record
 |
 v
Save account and transaction
 |
 v
Display success message
```

### 7.4 Transfer Money

```text
User
 |
 v
Main
 |
 v
InputUtil
 |
 v
Read account number and amount
 |
 v
Bank.transfer()
 |
 v
Find sender and receiver
 |
 v
Validate accounts and amount
 |
 v
Check sender balance
 |
 v
Prepare balance updates
 |
 v
Deduct from sender
 |
 v
Add to receiver
 |
 v
Create ONE Transaction record
 |
 v
Save updated accounts and transaction
 |
 v
Display success message
```

The transfer must be treated as one logical operation. If validation or persistence fails, the application must avoid leaving the accounts in an inconsistent state.

### 7.5 View Transaction History

```text
User
 |
 v
Main
 |
 v
InputUtil
 |
 v
Read account number
 |
 v 
Bank.getTransactionHistory()
 |
 v
Find relevant transactions
 |
 v
Match account number
 |
 v
Identify transaction direction
 |
 v
Display transaction history
```

For each account, a transaction is relevant when:

- Its account number matches `fromAccountNumber`, or
- Its account number matches `toAccountNumber`.

The application can determine whether the transaction is incoming or outgoing by checking which field matches the account.

---

## 8. Validation and Error Handling

The application will validate user input and banking operations.

| Validation | Expected Behaviour |
|---|---|
| Account number | Must exist |
| Account creation | Must generate a unique number |
| Account holder name | Must not be empty |
| Account type | Must be a valid enum value |
| Integer input | Must be a positive integer |
| String input | Must be a positive integer | 
| Decimal input | Must be a positive integer |
| Deposit amount | Must be greater than zero |
| Withdrawal amount | Must be greater than zero |
| Transfer amount | Must be greater than zero |
| Withdrawal balance | Must be sufficient |
| Transfer balance | Sender must have sufficient balance |
| Transfer accounts | Sender and receiver must be different |
| Transaction ID | Must be unique |
| File recods | Must follow the expected recode format |
| File operations | Must handle read/write errors |

Custom exceptions will be used for banking-specific validation failures.

Invalid console input and file errors will also be handled appropriately.

---

## 9. Important Design Decisions

### 9.1 Encapsulation

Account properties will be private, and balance modifications will happen through controlled methods.

### 9.2 BigDecimal

`BigDecimal` will be used instead of `double` for monetary calculations to avoid common floating-point precision issues.

### 9.3 Enumerations

`AccountType` and `TransactionType` will restrict values to predefined constants and improve type safety.

### 9.4 Collections

A `Map` will manage accounts by account number, while a `List` will maintain transaction records.

### 9.5 Separation of Concerns

Each class will have a specific responsibility. Presentation, business logic, data models, exceptions, and file operations will remain separate.

### 9.6 Input Validation

Reusable input validation methods will be maintained in `InputUtil` to avoid duplicated console input logic.

### 9.7 Transaction Tracking

Every successful banking operation will have a unique transaction ID. Transfers will contain both sender and receiver account numbers in one transaction record.

### 9.8 Data Consistency

Balance changes and transaction records must remain consistent. The application should validate operations before modifying balances and use a safe persistence strategy, such as writing updated data to temporary files before replacing existing files.

---

## 10. Future Improvements

The application can be extended with:

- MySQL database integration.
- Spring Boot REST API.
- User authentication and authorization.
- Role-based access control.
- JUnit 5 unit testing.
- Mockito service testing.
- Database transaction management.
- Web-based user interface.
- Docker-based deployment.

---

## 11. Conclusion

This system design provides a foundation for implementing a modular banking application using Core Java.

The design emphasizes Object-Oriented Programming, account management, transaction tracking, enum-based type safety, data persistence, exception handling, and consistency during money transfers.

The project can later be extended into a database-driven backend application using Spring Boot.