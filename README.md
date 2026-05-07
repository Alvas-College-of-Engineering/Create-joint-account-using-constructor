# 🏦 VaultBank — Joint Banking System

A comprehensive web-based Joint Account Banking System built with Java, demonstrating core Java programming concepts including JDBC, Servlets, JSP, and Object-Oriented Programming with parameterized constructors.

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Tomcat](https://img.shields.io/badge/Tomcat-10.x-yellow.svg)](https://tomcat.apache.org/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

---

## 📑 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Architecture](#architecture)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Project Structure](#project-structure)
- [Java Concepts Demonstrated](#java-concepts-demonstrated)
- [Database Schema](#database-schema)
- [Usage](#usage)
- [Author](#author)

---

## ✨ Features

### Account Features
- 🏦 Create joint accounts with two holders using parameterized constructors
- 💰 Real-time balance tracking and updates
- ✅ Deposit funds with instant balance reflection
- 🔒 Withdrawal with overdraft protection
- 📊 Complete transaction history with timestamps

### System Features
- 🚫 Insufficient balance prevention
- 🎯 Input validation for all operations
- 💾 Persistent data storage with MySQL
- 🌐 Web-based interface with JSP pages
- ⚡ Fast JDBC-based database operations
- 🔒 SQL injection prevention with PreparedStatements

---

## 🛠️ Technologies Used

| Technology | Purpose | Version |
|------------|---------|---------|
| **Java** | Core programming language | 11+ |
| **JDBC** | Database connectivity | Built-in |
| **Servlets** | Web request handling | Jakarta EE 9+ |
| **JSP** | Dynamic web pages | 2.3+ |
| **MySQL** | Relational database | 8.0+ |
| **Apache Tomcat** | Servlet container | 10.x |
| **Maven** | Build tool | 3.9+ |

---

## 🏗️ Architecture

The project follows a **3-tier MVC architecture**:

```
┌─────────────────────────────────────────┐
│        Presentation Layer               │
│     (JSP Pages — index, dashboard)      │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│       Business Logic Layer              │
│  (Servlets — Create, Deposit, Withdraw) │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│        Data Access Layer                │
│      (AccountDAO — JDBC Queries)        │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│            Database                     │
│     (MySQL — joint_accounts, txns)      │
└─────────────────────────────────────────┘
```

**Design Patterns Used:**
- MVC (Model-View-Controller)
- DAO (Data Access Object)
- Parameterized Constructor (OOP)

---

## 📦 Prerequisites

- **JDK 11 or higher** — [Download](https://adoptium.net)
- **Apache Tomcat 10.x** — [Download](https://tomcat.apache.org/download-10.cgi)
- **MySQL 8.0+** — [Download](https://dev.mysql.com/downloads/installer)
- **Apache Maven 3.9+** — [Download](https://maven.apache.org/download.cgi)
- **VS Code** with Java Extension Pack

---

## 🚀 Installation

### Step 1 — Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/joint-banking-system.git
cd joint-banking-system
```

### Step 2 — Setup MySQL Database

Open MySQL Command Line and run:

```sql
CREATE DATABASE bankdb;
USE bankdb;

CREATE TABLE joint_accounts (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(50) UNIQUE NOT NULL,
    holder1_name   VARCHAR(100) NOT NULL,
    holder2_name   VARCHAR(100) NOT NULL,
    balance        DOUBLE DEFAULT 0,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE transactions (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(50) NOT NULL,
    type           ENUM('DEPOSIT','WITHDRAWAL') NOT NULL,
    amount         DOUBLE NOT NULL,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Step 3 — Configure Database Password

Edit `src/main/java/com/bank/dao/AccountDAO.java`:

```java
private static final String PASS = "your_mysql_password"; // ← update this
```

### Step 4 — Build the Project

```bash
mvn clean package
```

You should see:
```
BUILD SUCCESS
target/JointBankingSystem-1.0.war
```

### Step 5 — Deploy to Tomcat

```bash
# Windows
copy target\JointBankingSystem-1.0.war C:\tomcat\webapps\

# Start Tomcat
C:\tomcat\bin\startup.bat
```

### Step 6 — Open in Browser

```
http://localhost:8080/JointBankingSystem-1.0/
```

---

## 📁 Project Structure

```
JointBankingSystem/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/bank/
│       │       ├── model/
│       │       │   └── JointAccount.java          # Entity with parameterized constructor
│       │       ├── dao/
│       │       │   └── AccountDAO.java            # JDBC database operations
│       │       └── servlet/
│       │           ├── CreateAccountServlet.java  # Handles account creation
│       │           ├── DepositServlet.java        # Handles deposits
│       │           └── WithdrawServlet.java       # Handles withdrawals
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml                        # Servlet configuration
│           ├── index.jsp                          # Home / login page
│           ├── createAccount.jsp                  # Account creation form
│           └── dashboard.jsp                      # Account dashboard + transactions
│
└── pom.xml                                        # Maven build configuration
```

---

## 🎯 Java Concepts Demonstrated

### OOP & Constructors
- ✅ **Parameterized Constructor** — Initializes joint account with two holders, account number, and balance
- ✅ **Encapsulation** — Private fields with public getters/setters in JointAccount model
- ✅ **Inheritance** — Servlets extend HttpServlet

### JDBC
- ✅ **Connection Management** — DriverManager with MySQL connector
- ✅ **PreparedStatement** — Parameterized queries to prevent SQL injection
- ✅ **ResultSet** — Processing query results into Java objects
- ✅ **Transaction Logging** — Atomic insert after each deposit/withdrawal

### Servlets & JSP
- ✅ **Servlet Lifecycle** — doPost() handling for all form submissions
- ✅ **Request/Response** — Parameter extraction and redirect after operations
- ✅ **JSP Scriptlets** — Dynamic balance and transaction rendering
- ✅ **WebServlet Annotation** — URL mapping with @WebServlet

---

## 🗄️ Database Schema

### joint_accounts

| Column | Type | Constraints |
|--------|------|-------------|
| id | INT | PRIMARY KEY, AUTO_INCREMENT |
| account_number | VARCHAR(50) | UNIQUE, NOT NULL |
| holder1_name | VARCHAR(100) | NOT NULL |
| holder2_name | VARCHAR(100) | NOT NULL |
| balance | DOUBLE | DEFAULT 0 |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP |

### transactions

| Column | Type | Constraints |
|--------|------|-------------|
| id | INT | PRIMARY KEY, AUTO_INCREMENT |
| account_number | VARCHAR(50) | NOT NULL |
| type | ENUM | 'DEPOSIT' or 'WITHDRAWAL' |
| amount | DOUBLE | NOT NULL |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP |

**Relationship:** One joint_account → Many transactions (1-to-Many)

---

## 📖 Usage

### Create a Joint Account
1. Go to home page → click **"Open Joint Account"**
2. Enter Account Number (e.g. `JA-2025-001`)
3. Enter both holder names and initial balance
4. Click **Create Account**

### Deposit Funds
1. On the dashboard, enter amount in the **Deposit** box
2. Click **+ Deposit** button
3. Balance updates instantly and transaction is logged

### Withdraw Funds
1. On the dashboard, enter amount in the **Withdraw** box
2. Click **− Withdraw** button
3. System checks balance — blocks overdraft automatically

### View Transaction History
- All deposits and withdrawals are listed on the dashboard with timestamps

---

## 🧪 Sample Test Data

| Account Number | Holder 1 | Holder 2 | Initial Balance |
|---|---|---|---|
| JA-2025-001 | Rahul Sharma | Priya Sharma | ₹50,000 |
| JA-2025-002 | Amit Verma | Sneha Verma | ₹1,00,000 |

---

## 🔮 Future Enhancements

- [ ] User authentication and login
- [ ] PDF statement generation
- [ ] Email notifications on transactions
- [ ] Multiple account types (savings, current)
- [ ] Interest calculation module
- [ ] Mobile-responsive UI improvements
- [ ] RESTful API for mobile apps
- [ ] Connection pooling (HikariCP)

---

## 👤 Author

**Anushree Dhanashetti**
- USN: 4AL23CS020
- Course: Advanced Java (BCS613D)
- Department: Computer Science and Engineering
- Institution: Alva's Institute of Engineering and Technology (AIET)

---

## 📄 License

This project is licensed under the MIT License.

---

## 🙏 Acknowledgments

- [Oracle Java Docs](https://docs.oracle.com/en/java/)
- [Jakarta EE Servlet Docs](https://jakarta.ee/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Apache Tomcat](https://tomcat.apache.org/)

---

© 2025 Anushree Dhanashetti (4AL23CS020) — Joint Banking System | Advanced Java Assignment (BCS613D)
Alva's Institute of Engineering and Technology, Computer Science and Engineering Department
