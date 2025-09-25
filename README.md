# 🎓 Attendance Management System

## 📌 Project Overview
The **Attendance Management System** is a Java-based application that allows institutions to manage student attendance records efficiently.  
It demonstrates important **Core Java** concepts such as **OOP, packages, exception handling, interfaces, and JDBC for database connectivity**.  
The project is structured in a modular way for better code reusability and maintainability.

---

## 🛠 Features
- Add and manage student records
- Mark and calculate student attendance
- Database connection using JDBC
- Custom exception handling:
  - `IdNotFoundException`
  - `NameNotFoundException`
  - `ResourceNotFoundException`
- Clean and modular code with packages:
  - `model` → Student class
  - `services` → Attendance services
  - `util` → Database connection utility
  - `exceptionhandling` → Custom exceptions

---

## 📂 Project Structure
AttendanceManagementSystem/
│-- src/
│ ├── com/acc/TestClient.java
│ ├── com/acc/model/Student.java
│ ├── com/acc/services/AttendanceImpl.java
│ ├── com/acc/services/AttendanceCalculatable.java
│ ├── com/acc/util/DBConnection.java
│ └── com/acc/exceptionhandling/*.java
│
│-- bin/ (compiled class files)
│-- .classpath / .project (Eclipse configs)

🖥️ Technologies Used

Java (Core Java, OOP, Exception Handling)

JDBC (Database connectivity)

Eclipse IDE
