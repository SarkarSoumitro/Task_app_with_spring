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
- `DELETE /api/v1/task/{taskId}` - Delete a task

## Testing

The project includes tests for the application, service layer, and repository layer:

- `TaskAppWithSpringBootApplicationTests` - verifies the Spring Boot application context loads
- `TaskServiceImplTest` - unit tests for task creation, listing, updating, not-found handling, and deletion
- `TaskRepositoryTest` - JPA tests for save, find, find-all, delete, and exists-by-id behavior

Run the full test suite with:

```bash
mvn test
```

### What the tests cover

- Creating a task sets the default status to `OPEN`
- Listing tasks returns all stored tasks
- Updating a task changes title, description, status, and priority
- Updating a missing task raises `TaskNotFoundException`
- Deleting a task removes it from the repository
- The repository persists and retrieves task records correctly

