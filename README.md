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

## Architecture

A layered application in which each layer depends only on the one below it. The API models, service models and database entity are kept separate, and `TaskMapper` converts between them.

```mermaid
flowchart TD
    Client([Client])

    subgraph Web["Web layer"]
        C["TaskController<br/>/api/v1/task"]
        M["TaskMapper"]
        E["GlobalExceptionHandler"]
    end

    subgraph Service["Service layer"]
        S["TaskService<br/>TaskServiceImpl"]
    end

    subgraph Data["Data layer"]
        R["TaskRepository<br/>Spring Data JPA"]
    end

    DB[(H2 in-memory)]

    Client -->|JSON| C
    C <-->|convert models| M
    C -->|CreateTaskRequest<br/>UpdateTaskRequest| S
    S -->|Task entity| R
    R --> DB
    C -. validation error .-> E
    S -. TaskNotFoundException .-> E
    E -->|ErrorDto| Client
```

### Package layout

```text
com.example.Task.App.with.spring.boot
|- controller      TaskController and GlobalExceptionHandler
|- domain          CreateTaskRequest and UpdateTaskRequest (service models)
|  |- dto          API request, response and error models
|  `- entity       Task, TaskStatus, TaskPriority
|- exception       TaskNotFoundException
|- mapper          TaskMapper interface, implementation in impl
|- repository      TaskRepository
`- service         TaskService interface, implementation in impl
```

### Request flow

Updating a task shows every layer, including both error paths:

```mermaid
sequenceDiagram
    actor Client
    participant C as TaskController
    participant M as TaskMapper
    participant S as TaskServiceImpl
    participant R as TaskRepository
    participant E as GlobalExceptionHandler

    Client->>C: PUT /api/v1/task/{taskId}
    alt Invalid body
        C->>E: MethodArgumentNotValidException
        E-->>Client: 400 with ErrorDto
    else Valid body
        C->>M: fromDto(UpdateTaskRequestDto)
        M-->>C: UpdateTaskRequest
        C->>S: updateTask(taskId, request)
        S->>R: findById(taskId)
        alt Task not found
            S->>E: TaskNotFoundException
            E-->>Client: 400 with ErrorDto
        else Task found
            S->>R: save(task)
            S-->>C: Task
            C->>M: toDto(task)
            M-->>C: TaskDto
            C-->>Client: 200 with TaskDto
        end
    end
```

### Data model

The application has one table, `tasks`:

| Column | Type | Notes |
|---|---|---|
| `id` | UUID | Primary key, generated |
| `title` | String | Required, up to 255 characters |
| `description` | String | Optional, up to 1000 characters |
| `due_date` | Date | Optional, today or later |
| `status` | Enum | `OPEN` or `COMPLETE`; new tasks start as `OPEN` |
| `priority` | Enum | `HIGH`, `MEDIUM` or `LOW` |
| `created` | Timestamp | Set on creation; tasks are listed in this order |
| `updated` | Timestamp | Set on creation |

`created` and `updated` are internal and are not returned by the API. Because H2 runs in memory, all data is lost when the application stops.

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

