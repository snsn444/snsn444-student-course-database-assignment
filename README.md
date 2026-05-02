# Student Course CRUD Assignment

This version implements Question 1 as an academic records application using Spring Boot, JSP, JPA, and H2.

## Entities

- `Course`: id, code, title, instructor
- `Student`: id, fullName, email, semester, course

Relationship: one course can have many enrolled students; each student belongs to one course.

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080/books`.

## Test

```bash
mvn test
```
