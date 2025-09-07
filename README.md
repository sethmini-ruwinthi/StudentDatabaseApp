# StudentDatabaseApp

A simple Java console application that manages student records using MySQL.  
Supports **CRUD operations** (Create, Read, Update, Delete) and **search by name**.

---

## Features

- Create `students` table if it doesn’t exist.
- Insert, update, delete student records.
- Display all student records.
- Search students by name.
- Uses **JDBC** with `PreparedStatement` for safe database operations.
- Transaction handling and input validation included.

---

## Setup Instructions

1. **Install MySQL** if not already installed.

2. **Create a database** for the project by running the following command in MySQL:  
```sql
CREATE DATABASE studentdb;
```

3. **Update database** credentials in `StudentDatabaseApp.java` if needed:
```java
static final String JDBC_URL = "jdbc:mysql://localhost:3306/studentdb";
static final String USER = "root";
static final String PASSWORD = "your_password";
```

4. **Add the MySQL JDBC Driver** (`mysql-connector-java.jar`) to project's classpath.

5. **Compile and run the program**:
```bash
javac StudentDatabaseApp.java
java StudentDatabaseApp
```

---

## Prerequisites 

-MySQL JDBC Driver (`mysql-connector-java`) should be added to project classpath.
-For demo purposes, the program clears existing records in the `students` table on each run.
-Input validation is basic; only minimal checks are implemented.