# Kotlin Practice

## Description

A mini project created to improve my Kotlin skills by practicing
architecture principles, dependency injection, and unit testing.

## Project Structure

```text
architecture/
├── domain/
│   ├── Task.kt
│   ├── TaskRepository.kt
│   └── CompleteTaskUseCase.kt
└── data/
    └── InMemoryTaskRepository.kt

test/
└── CompleteTaskUseCaseTest.kt
```

## Components

### Domain Layer

| Component | Description |
| --- | --- |
| `Task` | Data class representing a task. |
| `TaskRepository` | Interface defining data access operations. |
| `CompleteTaskUseCase` | Handles the business logic for completing a task. |

### Data Layer

| Component | Description |
| --- | --- |
| `InMemoryTaskRepository` | Repository implementation that stores tasks in memory. |

### Unit Tests

| Component | Description |
| --- | --- |
| `FakeTaskRepository` | Repository implementation used for testing. |
| `CompleteTaskUseCaseTest` | Validates the use case behavior. |

## Concepts Practiced

- Clean Architecture principles
- Separation of concerns
- Dependency injection
- Repository pattern
- Immutability
- Unit testing with JUnit
