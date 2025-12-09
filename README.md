# Banking Management System

A simple **Banking Management System** developed using **Java, JDBC, Servlets, JSP, and MySQL**.  
This project allows users to register, login, and view account details via a web interface.

---

## Features

- User registration and login  
- View account details (account number, name, balance)  
- Simple and user-friendly web interface  

---

## Technologies Used

- **Backend:** Java (Servlets & JDBC)  
- **Frontend:** JSP, HTML, CSS  
- **Database:** MySQL  
- **IDE:** Eclipse IDE  
- **Web Server:** Apache Tomcat  

---

## Database Design

### Table: `account`
| Column Name | Data Type     | Description                   |
|-------------|--------------|-------------------------------|
| num         | INT          | Account number (not primary)  |
| name        | VARCHAR(50)  | Name of account holder        |
| balance     | DECIMAL(10,2)| Current account balance       |

### Table: `register`
| Column Name | Data Type     | Description                   |
|-------------|--------------|-------------------------------|
| username    | VARCHAR(50)  | User login name               |
| password    | VARCHAR(50)  | User password                 |

---

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <your-repository-url>

### 2. Setup MySQL Database
Create a database banking_app.
Create the two tables:

CREATE TABLE register (
    username VARCHAR(50),
    password VARCHAR(50)
);

CREATE TABLE account (
    num INT,
    name VARCHAR(50),
    balance DECIMAL(10,2)
);

Update database credentials in DBConnection.java:
String url = "jdbc:mysql://localhost:3306/banking";
String username = "root";
String password = "root";

3. Setup in Eclipse
Import project: File → Import → Existing Java Project
Configure Apache Tomcat server in Eclipse
Deploy the project to Tomcat

4. Run the Application
Open browser and visit: http://localhost:8080/BankingApp/
Register a new user or login to view account details

### Folder Structure
---
BankingApp/
├── src/
│   ├── com.bank.servlet/       # Java Servlets
│   ├── com.bank.dao/           # Database access classes
├── WebContent/
│   ├── index.jsp
│   ├── login.jsp
│   ├── register.jsp
│   ├── account.jsp
├── lib/                        # Required libraries (JDBC driver)
├── README.md
---

### Future Enhancements
Add deposit and withdrawal functionality
Implement fund transfer between accounts
Improve UI using Bootstrap or other CSS frameworks

