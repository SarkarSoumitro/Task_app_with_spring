
package com.example.Task.App.with.spring.boot.taskRepositoryTest;

import com.example.Task.App.with.spring.boot.domain.entity.Task;
import com.example.Task.App.with.spring.boot.domain.entity.TaskStatus;
import com.example.Task.App.with.spring.boot.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.example.Task.App.with.spring.boot.domain.entity.TaskPriority.HIGH;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;


    // SAVE + FIND BY ID

    @Test
    void shouldSaveAndFindTaskById() {

        // Arrange
        Task task = new Task(
                null,
                "Learn Spring Boot",
                "Learn Repository Testing",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );


        // Act
        Task savedTask = taskRepository.save(task);

        Optional<Task> result =
                taskRepository.findById(savedTask.getId());


        // Assert
        assertTrue(result.isPresent());

        assertEquals(
                "Learn Spring Boot",
                result.get().getTitle()
        );

        assertEquals(
                "Learn Repository Testing",
                result.get().getDescription()
        );

        assertEquals(
                TaskStatus.OPEN,
                result.get().getStatus()
        );

        assertEquals(
                HIGH,
                result.get().getPriority()
        );
    }


    // FIND ALL

    @Test
    void shouldFindAllTasks() {

        // Arrange
        Task task1 = new Task(
                null,
                "Task 1",
                "Description 1",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        Task task2 = new Task(
                null,
                "Task 2",
                "Description 2",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        taskRepository.save(task1);
        taskRepository.save(task2);


        // Act
        List<Task> result = taskRepository.findAll();


        // Assert
        assertNotNull(result);

        assertEquals(
                2,
                result.size()
        );
    }


    // DELETE

    @Test
    void shouldDeleteTask() {

        // Arrange
        Task task = new Task(
                null,
                "Task to Delete",
                "This task will be deleted",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        Task savedTask = taskRepository.save(task);

        UUID taskId = savedTask.getId();


        // Act
        taskRepository.deleteById(taskId);


        // Assert
        Optional<Task> result =
                taskRepository.findById(taskId);

        assertTrue(result.isEmpty());
    }


    // EXISTS BY ID

    @Test
    void shouldCheckIfTaskExists() {

        // Arrange
        Task task = new Task(
                null,
                "Existing Task",
                "Testing existsById",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        Task savedTask = taskRepository.save(task);


        // Act
        boolean exists =
                taskRepository.existsById(savedTask.getId());


        // Assert
        assertTrue(exists);
    }


    // FIND BY ID - TASK NOT FOUND

    @Test
    void shouldReturnEmptyWhenTaskDoesNotExist() {

        // Arrange
        UUID randomId = UUID.randomUUID();


        // Act
        Optional<Task> result =
                taskRepository.findById(randomId);


        // Assert
        assertTrue(result.isEmpty());
    }
}

