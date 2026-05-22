# STUDENT PORTAL-FULL STACK CRUD APPLICATION

A full-stack Student Management System built using Spring Boot, MySQL, HTML, CSS, and JavaScript.

## Features

* Add Student
* View All Students
* Update Student
* Delete Student
* Responsive Student Portal Website

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* HTML
* CSS
* JavaScript
* Maven
* Postman

## API Endpoints

### Add Student

`POST /students`

### Get All Students

`GET /students`

### Update Student

`PUT /students/{id}`

### Delete Student

`DELETE /students/{id}`

## Sample JSON

```json
{
  "name": "Dhanu",
  "department": "CSE",
  "age": 20
}
```

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Configure MySQL database in `application.properties`
4. Run `StudentPortalApplication.java`
5. Open browser: `http://localhost:8080`

## Project Description

This project is a Student Portal Management System where users can add, view, update, and delete student records. The frontend website communicates with Spring Boot REST APIs connected to a MySQL database.

## Author

Dhadchayanandhakumar
