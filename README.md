Student Portal - Full Stack CRUD Application


A Student Management REST API built using Spring Boot, MySQL, and JPA.

## Features
- Add Student
- Get All Students
- Update Student
- Delete Student

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## API Endpoints

### Add Student
POST /students

### Get All Students
GET /students

### Update Student
PUT /students/{id}

### Delete Student
DELETE /students/{id}

## Sample JSON

{
  "name": "Dhanu",
  "department": "CSE",
  "age": 20
}

## How to Run
1. Clone repository
2. Open in IntelliJ IDEA
3. Configure MySQL database
4. Run `StudentPortalApplication.java`
5. Test APIs using Postman
