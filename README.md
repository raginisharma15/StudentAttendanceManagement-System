# Student Attendance Management System

## Overview

A console-based Java application using JDBC and MySQL to manage student records and track attendance.

---

## Features

* Add student
* View all students
* Search by College ID
* Filter by batch (CA/CB)
* Calculate attendance & detect short attendance (<75%)
* Count total students

---

## Tech Stack

* Java (JDBC)
* MySQL
* MySQL Connector/J

---

## Structure

```
src/
 ├── Main.java
 ├── model/
 ├── database/
 └── service/

lib/
 └── mysql-connector-j.jar
```

---

## Run

```
javac -cp "lib/mysql-connector-j.jar:src" src/Main.java
java -cp "lib/mysql-connector-j.jar:src" Main
```

---

## Author

Ragini Sharma
