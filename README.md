# Student Management System

## Project Overview
The Student Management System is a backend application developed using Java and Spring Boot with PostgreSQL as the database. It provides functionality to manage student records efficiently, including CRUD operations along with advanced features such as search, sorting, and pagination.

---

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- RESTful APIs

---

## Features

### Core Functionalities
- Create new student records
- Retrieve student details
- Update existing student information
- Delete student records

### Advanced Functionalities
- Search students by name
- Sort students by name
- Pagination for handling large datasets

---

## Database Configuration
- Database: PostgreSQL
- ORM: Hibernate (via Spring Data JPA)
- Tables are auto-generated using entity mappings

---

## API Endpoints 

- GET /students → Retrieve all students (supports pagination)
- GET /students/{id} → Retrieve student by ID
- POST /students → Create new student
- PUT /students/{id} → Update student
- DELETE /students/{id} → Delete student
- GET /students/search?name= → Search students by name
- GET /students/sort?field=name → Sort students by name

---

## Setup Instructions

1.Clone the repository
2.Open project in IDE(Intellij/ Eclipse / VS code)
3.Configure PSQL Database
4.Run SpringBoot application
5.Open browser and test API/UI