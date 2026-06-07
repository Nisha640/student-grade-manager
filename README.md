# Student Grade Management System

A Java console application to manage student records and grades using JDBC and MySQL. Demonstrates core Java, JDBC connectivity, CRUD operations, and MVC architecture.

## Features

- Add new students with name, email, and marks
- Automatic grade calculation (A+, A, B, C, D, F)
- View all students sorted by marks (highest first)
- Search student by ID
- Update student marks (grade auto-recalculated)
- Delete student records
- Clean tabular display of records

## Grade Scale

| Marks     | Grade |
|-----------|-------|
| 90 – 100  | A+    |
| 80 – 89   | A     |
| 70 – 79   | B     |
| 60 – 69   | C     |
| 50 – 59   | D     |
| Below 50  | F     |

## Tech Stack

- Java (Core Java, OOP)
- JDBC (Java Database Connectivity)
- MySQL (Database)
- MVC Architecture

## Project Structure

```
student-grade-manager/
└── src/
    └── com/nisha/
        ├── Main.java                   # Entry point & menu
        ├── model/
        │   └── Student.java            # Student entity with grade logic
        ├── dao/
        │   └── StudentDAO.java         # CRUD database operations
        └── util/
            └── DBConnection.java       # MySQL JDBC connection
```

## Setup & Run

### Prerequisites
- Java JDK 17+
- MySQL Server
- MySQL Connector/J (JDBC Driver)

### Database Setup
```sql
CREATE DATABASE student_db;
```

### Configuration
Update `DBConnection.java` with your MySQL credentials:
```java
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

### Compile & Run
```bash
javac -cp .;mysql-connector-j-8.x.x.jar src/com/nisha/**/*.java src/com/nisha/Main.java
java -cp .;mysql-connector-j-8.x.x.jar com.nisha.Main
```

## Author

**Nisha Hanamashetty**  
[LinkedIn](https://www.linkedin.com/in/nisha-hanamashetty-3a98712b6/) | [GitHub](https://github.com/Nisha640)
