# Task App with Spring Boot

A simple REST API built with Spring Boot for managing tasks. This project supports creating, listing, and updating tasks, with input validation, global exception handling, and H2 database integration for easy local development and testing.

## Features

- Create a new task
- List all tasks
- Update an existing task
- Request body validation using Jakarta Validation
- Centralized exception handling with `@ControllerAdvice`
- H2 in-memory database support
- Spring Data JPA for persistence

## Tech Stack

- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Maven

## API Endpoints

- `POST /api/v1/task` - Create a task
- `GET /api/v1/task` - Get all tasks
- `PUT /api/v1/task/{taskId}` - Update a task
- `DELETE /api/v1/task/{taskId}` - delete a task

