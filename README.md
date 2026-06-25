# 🎓 Student Result Management System

A Java console application for managing student records and academic results, connected to a MySQL database. Built as a portfolio project demonstrating OOP, JDBC, and database-driven development.

## 🛠️ Tech Stack
- **Language:** Java 17+
- **Database:** MySQL (via JDBC)
- **Architecture:** OOP with DAO pattern
- **Interface:** Console/Command Line

## 📁 Project Structure
```
StudentResultSystem/
├── schema.sql                          # Database schema + seed data
├── lib/
│   └── mysql-connector-j-8.x.jar      # MySQL JDBC driver
└── src/main/java/com/studentresult/
    ├── Main.java                       # Entry point + menu system
    ├── Student.java                    # Student entity
    ├── Result.java                     # Result entity + grade logic
    ├── StudentDAO.java                 # Student database operations
    ├── ResultDAO.java                  # Result database operations
    └── DatabaseConnection.java        # JDBC connection manager
```

## ✨ Features
- Add, view, search, and delete students
- Add results with automatic grade and overall mark calculation
- View full result transcript per student
- GPA calculation (4.0 scale)
- Top performing students report
- Grade scheme: D (80-100) | C (70-79) | P (50-69) | F (0-49)

## ⚙️ Setup

### 1. Database
Open phpMyAdmin and run `schema.sql` to create the database and seed data.

### 2. JDBC Driver
Download `mysql-connector-j` from [MySQL Downloads](https://dev.mysql.com/downloads/connector/j/) and place the `.jar` file in a `lib/` folder.

### 3. Compile
```bash
javac -cp lib/mysql-connector-j-8.x.jar -d out src/main/java/com/studentresult/*.java
```

### 4. Run
```bash
java -cp out:lib/mysql-connector-j-8.x.jar com.studentresult.Main
```

**Windows:**
```cmd
javac -cp lib\mysql-connector-j-8.x.jar -d out src\main\java\com\studentresult\*.java
java -cp "out;lib\mysql-connector-j-8.x.jar" com.studentresult.Main
```

## 🌍 Context
Built by Tasimbiswa Kandemiiri — Year 2 Software Engineering student at TelOne Centre for Learning, Harare, Zimbabwe.
