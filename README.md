# MySQL JDBC Connection Program

## Project Structure
```
JavaProject/
├── src/
│   └── com/example/jdbc/
│       └── MySQLJDBCConnection.java
├── lib/
│   └── mysql-connector-j-9.6.0.jar
├── bin/
│   └── (compiled .class files)
└── README.md
```

## Overview
This is a simple Java program that demonstrates how to connect to a MySQL database using JDBC (Java Database Connectivity).

## Prerequisites
1. **MySQL Server** - Installed and running on your system
2. **MySQL Connector/J** - JDBC driver for MySQL
3. **Java Development Kit (JDK)** - Version 8 or higher

## Setup Instructions

### 1. MySQL Connector/J
- JAR file located in: `lib/mysql-connector-j-9.6.0.jar`

### 2. Create MySQL Database and User
```sql
CREATE DATABASE testdb;
CREATE USER 'root'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON testdb.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Configure the Program
Edit the following constants in `src/com/example/jdbc/MySQLJDBCConnection.java`:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "your_password";
```

## Compilation and Execution (from project root directory)

### On Windows (Command Prompt):
```bash
javac -cp "lib/mysql-connector-j-9.6.0.jar" -d bin src/com/example/jdbc/MySQLJDBCConnection.java
java -cp "lib/mysql-connector-j-9.6.0.jar;bin" com.example.jdbc.MySQLJDBCConnection
```

### On Linux/Mac (Terminal):
```bash
javac -cp "lib/mysql-connector-j-9.6.0.jar" -d bin src/com/example/jdbc/MySQLJDBCConnection.java
java -cp "lib/mysql-connector-j-9.6.0.jar:bin" com.example.jdbc.MySQLJDBCConnection
```

**Explanation:**
- `-cp` - Sets the classpath to include the MySQL JAR
- `-d bin` - Outputs compiled classes to the bin directory
- `com.example.jdbc.MySQLJDBCConnection` - Fully qualified class name (package + class)

## Features
- ✓ Loads MySQL JDBC Driver
- ✓ Establishes database connection
- ✓ Creates a sample table
- ✓ Inserts sample data
- ✓ Retrieves and displays data
- ✓ Proper exception handling
- ✓ Resource cleanup (close connections)

## Expected Output
```
MySQL Driver loaded successfully!
Connection established successfully!
Table created or already exists!
1 row(s) inserted!

Data from database:
ID: 1, Name: John Doe, Email: john@example.com

Connection closed!
```

## Troubleshooting

**Issue:** `ClassNotFoundException: com.mysql.cj.jdbc.Driver`
- **Solution:** Ensure MySQL Connector/J JAR is in the classpath

**Issue:** `SQLException: Access denied for user`
- **Solution:** Check your database credentials (username/password)

**Issue:** `SQLException: Unknown database`
- **Solution:** Create the database 'testdb' first using MySQL command line

## Key Components
- `DriverManager.getConnection()` - Establishes database connection
- `Statement` - Used to execute SQL queries
- `ResultSet` - Stores query results
- Try-finally blocks - Ensures proper resource cleanup
