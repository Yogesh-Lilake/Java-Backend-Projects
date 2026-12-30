# Student Management System

A console-based Student Management System developed using **Core Java** and Object-Oriented Programming (OOP) principles. This project provides a menu-driven interface to perform CRUD operations on student records, including adding, viewing, searching, updating, and deleting students.

## Features

- **Add Student:** Register new students with unique student IDs.
- **View All Students:** Display all registered student records.
- **Search Student:** Find student records using their unique ID.
- **Update Student:** Modify existing student information.
- **Delete Student:** Remove student records with deletion confirmation.
- **Input Validation:** Validate numeric inputs, marks, and email formats.
- **Duplicate ID Prevention:** Prevent registration using an existing student ID.
- **Empty Input Handling:** Reject empty name, email, and course values.
- **Exception Handling:** Handle invalid numeric inputs without terminating the application.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| OOP | Object-oriented application design |
| ArrayList | In-memory student record storage |
| Scanner | Console input handling |
| Regular Expressions (Regex) | Name & Email format validation |
| Exception Handling | Handle invalid inputs |
| Git & GitHub | Version control |

## Project Structure

```text
Student-Management-System/
│
├── src/
│   └── com/
│       └── studentmanagement/
│           │
│           ├── Main.java
│           │
│           ├── model/
│           │   ├── Person.java
│           │   └── Student.java
│           │
│           ├── service/
│           │   └── StudentService.java
│           │
│           └── util/
│               └── InputUtil.java
│
├── .gitignore
└── README.md
```

## Application Architecture

The application follows a simple layered structure to separate responsibilities.

| Class | Responsibility |
|---|---|
| `Main` | Application entry point and menu management |
| `Person` | Stores common person properties such as name and email |
| `Student` | Represents a student and extends the Person class |
| `StudentService` | Handles student CRUD operations and record management |
| `InputUtil` | Provides reusable input reading and validation methods |

## OOP Concepts Implemented

- **Encapsulation:** Uses private fields with public getters and setters.
- **Inheritance:** `Student` extends `Person` to reuse common properties.
- **Polymorphism:** `Student` overrides `displayDetails()` and `toString()`.
- **Constructors:** Initialize Person and Student objects.
- **Method Overriding:** Provides specialized student detail display behavior.

## Validation and Error Handling

The application implements the following validations:

- Student ID must be a positive integer.
- Student IDs must be unique.
- Student name, email, and course cannot be empty.
- Student name follow a basic name format.
- Email must follow a basic email format.
- Marks must be between `0` and `100`.
- Non-finite numeric values such as `NaN` and `Infinity` are rejected.
- Invalid numeric input is handled using `NumberFormatException`.

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17 or later)
- IntelliJ IDEA, Eclipse, or another Java IDE
- Git

### Clone the Repository

```bash
git clone https://github.com/Yogesh-Lilake/Java-Backend-Projects.git
```

### Navigate to the Project

```bash
cd 01-core-java/Student-Management-System
```

### Run the Application

Open the project in your preferred Java IDE and execute `Main.java`.

Alternatively, compile and run using the terminal:

```bash
javac -d out -sourcepath src src/com/studentmanagement/Main.java
java -cp out com.studentmanagement.Main
```

## Application Menu

```text
==== STUDENT MANAGEMENT SYSTEM ====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
====================================
Enter your choice:
```

## Data Storage

Student records are currently stored in an `ArrayList` during application execution.

**Note:** This version uses in-memory storage. Student records are not persisted after the application terminates.

## Future Improvements

- [ ] Implement file handling for persistent data storage.
- [ ] Integrate JDBC for database connectivity.
- [ ] Use MySQL for permanent student record storage.
- [ ] Add JUnit 5 unit tests.
- [ ] Introduce Mockito for service-layer testing.
- [ ] Migrate the application to Spring Boot.
- [ ] Implement RESTful APIs.
- [ ] Add Spring Data JPA for database operations.
- [ ] Implement authentication and authorization using Spring Security.

## Learning Outcomes

- Core Java programming.
- Object-oriented programming principles.
- Java Collections Framework.
- CRUD operations.
- Exception handling.
- Regular Expressions.
- Input validation.
- Basic layered application architecture.

## Author

**Yogesh Lilake**

Java Backend Developer | MCA Student

---

*Part of the Java Backend Projects learning repository.*