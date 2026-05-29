# Student Record Management System

A JavaFX desktop application for managing student records.
Built with **Java 21**, **JavaFX 21**, **PostgreSQL**, and **Maven**.

---

## 📋 Features

| Feature | Description |
|---|---|
| **Add** | Inserts a new student (validates all fields first) |
| **Update** | Modifies the selected row (click a row first) |
| **Delete** | Removes the selected row with a confirmation dialog |
| **Clear** | Resets all input fields and deselects the table |
| **Search** | Search by name, course, or year level |
| **Row click** | Populates fields with the selected student's data |
| **Validation** | Prevents empty name, course, or unselected year level |
| **Status label** | Shows success/error feedback after each operation |

---

## 🏗️ Project Structure

```
src/
└── main/
    ├── java/
    │   ├── module-info.java
    │   └── com/example/studentmanagement/
    │       ├── app/          StudentApplication.java
    │       ├── controller/   StudentController.java
    │       ├── factory/      StudentWindowFactory.java
    │       ├── model/        Student.java, YearLevel.java
    │       ├── repository/   StudentRepository.java
    │       └── util/         Database.java
    └── resources/
        └── com/example/studentmanagement/
            └── main-view.fxml
```

---

## 🚀 Quick Start

### 1. Prerequisites
- Java 21+
- Maven 3.8+
- PostgreSQL 13+

### 2. Database Setup

```bash
psql -U postgres -c "CREATE DATABASE studentdb;"
psql -U postgres -d studentdb -f studentdb.sql
```

### 3. Configure `.env`

Copy `.env.example` to `.env` and fill in your credentials:

```
DB_URL=jdbc:postgresql://localhost:5432/studentdb
DB_USER=postgres
DB_PASSWORD=your_password
```

### 4. Run

```bash
mvn clean javafx:run
```

---

## 🛠️ Tech Stack

| Technology | Version |
|---|---|
| Java | 21 |
| JavaFX | 21.0.6 |
| PostgreSQL | 13+ |
| PostgreSQL JDBC | 42.7.11 |
| dotenv-java | 3.2.0 |
| Maven | 3.8+ |

---

## ⚠️ Common Errors

| Error | Fix |
|---|---|
| `FATAL: password authentication failed` | Check `DB_PASSWORD` in your `.env` |
| `Connection refused` | Make sure PostgreSQL is running |
| `relation "students" does not exist` | Run `studentdb.sql` first |
| `.env` file not found | Make sure `.env` is in the project root (same folder as `pom.xml`) |
