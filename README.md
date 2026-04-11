# Student Attendance Management System

A Java-based Student Attendance Management System with both GUI and Console interfaces.

## Project Structure

```
src/
├── dao/                    # Data Access Objects
│   └── StudentDAO.java
├── database/               # Database Connection
│   └── DBConnection.java
├── model/                  # Data Models
│   └── Student.java
├── service/                # Business Logic
│   └── StudentService.java
├── ui/                     # GUI Components
│   ├── LoginFrame.java
│   └── MainApplicationFrame.java
├── Main.java              # Console Application
└── MainGUI.java           # GUI Application Entry Point
```

## Features

- Add new students with attendance records
- View all students
- Check students with short attendance (<75%)
- View students by batch (CA/CB)
- Search student by College ID
- Count total students

## Database Configuration

Update database credentials in `src/database/DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/student_db";
private static final String USER = "root";
private static final String PASSWORD = "1518";
```

## Running the Application

### GUI Version (Recommended)

```bash
./run-gui.sh
```

Or manually:
```bash
java -cp "lib/mysql-connector-j-9.6.0.jar:src" MainGUI
```

**Login Credentials:**
- Username: `admin`
- Password: `admin123`

### Console Version

```bash
java -cp "lib/mysql-connector-j-9.6.0.jar:src" Main
```

## Compilation

To compile all files:
```bash
javac -cp "lib/mysql-connector-j-9.6.0.jar:src" -d src src/**/*.java src/*.java
```

## Requirements

- Java 8 or higher
- MySQL Server
- MySQL Connector/J (included in `lib/` directory)

## Database Schema

The application automatically creates the following table:

```sql
CREATE TABLE students (
    college_id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100),
    father_name VARCHAR(100),
    dob DATE,
    batch VARCHAR(10),
    total_classes INT,
    attended_classes INT
);
```

## Architecture

- **DAO Layer**: Handles all database operations
- **Service Layer**: Contains business logic
- **UI Layer**: Swing-based graphical interface
- **Model Layer**: Data transfer objects

## License

Educational Project
