# Student Management System

A Java Spring Boot based Student Management System with Admin and Student authentication, MySQL database integration, and CGPA management.

## Project Overview

The Student Management System is a web-based application designed to manage student information through separate Admin and Student access.

## Features

### Admin
- Admin authentication
- Add student details
- View student records
- Delete student records
- Manage student information

### Student
- Student authentication
- Student dashboard
- View personal profile details
- View department, register number, and email
- View overall CGPA

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- HTML
- CSS
- JavaScript
- Maven
- NetBeans IDE

## Screenshots

The application screenshots are available in the `screenshots` folder.

## Database Configuration

1. Install and start MySQL.
2. Create a database for the application.
3. Configure your database URL, username, and password in `src/main/resources/application.properties`.
4. Use `application-example.properties` as a configuration reference.

**Note:** Do not share your actual database credentials publicly.

## How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/sowmiyamanikandan-m/SM-StudentManagementSystem.git
   ```

2. Open the project in NetBeans or another Java IDE.
3. Configure the MySQL database connection.
4. Run the Spring Boot main class:

   `StudentManagementSystem.java`

5. Open the application in your browser:

   `http://localhost:8081`

## Project Status

Completed – Academic Portfolio Project.
