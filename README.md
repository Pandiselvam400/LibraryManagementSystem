# Library Management System 📚

A console-based Library Management System built with Core Java and MySQL.

## Technologies Used
- Java (Core)
- MySQL
- JDBC
- DAO Design Pattern

## Features
- Add, View, Search and Delete Books
- Register and View Members
- Issue Books to Members
- Return Books with Automatic Fine Calculation (₹5 per day after 14 days)

## Project Structure
src/library/
├── DBConnection.java   → MySQL connection
├── Book.java           → Book model
├── Member.java         → Member model
├── BookDAO.java        → Book operations
├── MemberDAO.java      → Member operations
├── IssueDAO.java       → Issue and Return operations
└── Main.java           → Menu and entry point
## Database Tables
- **books** → Stores book details
- **members** → Stores member details
- **issued_books** → Tracks issued and returned books with fine

## How to Run
1. Install MySQL and create database `library_db`
2. Run the SQL schema to create tables
3. Add MySQL Connector JAR to project
4. Update password in `DBConnection.java`
5. Run `Main.java`

## Fine Calculation Logic
- Free period: 14 days
- Fine: ₹5 per extra day
- Example: 20 days kept → (20-14) × ₹5 = ₹30 fine

## Author
Pandiselvam
