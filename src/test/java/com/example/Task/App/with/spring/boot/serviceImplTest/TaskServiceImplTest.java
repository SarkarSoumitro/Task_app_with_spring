package com.example.Task.App.with.spring.boot.serviceImplTest;

import com.example.Task.App.with.spring.boot.domain.CreateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.UpdateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.entity.Task;
import com.example.Task.App.with.spring.boot.domain.entity.TaskStatus;
import com.example.Task.App.with.spring.boot.exception.TaskNotFoundException;
import com.example.Task.App.with.spring.boot.repository.TaskRepository;
import com.example.Task.App.with.spring.boot.service.impl.TaskServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.example.Task.App.with.spring.boot.domain.entity.TaskPriority.HIGH;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskServiceImpl;

    @Test
    void shouldCreateTask(){
        //Arrange
        CreateTaskRequest createTaskRequest = new CreateTaskRequest(
                "Learn Spring Boot",
                "Learn unit testing",
                null,
                HIGH
        );

        Task savedTask = new Task(
                null,
                "Learn Spring Boot",
                "Learn unit testing",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );


        when(taskRepository.save(any(Task.class)))
                .thenReturn(savedTask);


      //Act
        Task result = taskServiceImpl.createTask(createTaskRequest);

        //Assert

        assertNotNull(result);

        assertEquals("Learn Spring Boot", result.getTitle());

        assertEquals(TaskStatus.OPEN, result.getStatus());

        assertEquals("Learn unit testing", result.getDescription());

        // verify
        verify(taskRepository).save(any(Task.class));


    }


    // LIST TASKS


    @Test
    void shouldReturnAllTasks() {

        // Arrange
        Task task1 = new Task(
                UUID.randomUUID(),
                "Task 1",
                "Description 1",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        Task task2 = new Task(
                UUID.randomUUID(),
                "Task 2",
                "Description 2",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        List<Task> tasks = List.of(
                task1,
                task2
        );

        when(taskRepository.findAll(any(Sort.class)))
                .thenReturn(tasks);


        // Act
        List<Task> result = taskServiceImpl.listTask();


        // Assert
        assertNotNull(result);

        assertEquals(
                2,
                result.size()
        );

        assertEquals(
                "Task 1",
                result.get(0).getTitle()
        );

        assertEquals(
                "Task 2",
                result.get(1).getTitle()
        );


        // Verify
        verify(taskRepository)
                .findAll(any(Sort.class));
    }



    // UPDATE TASK - SUCCESS

    @Test
    void shouldUpdateTask() {

        // Arrange
        UUID taskId = UUID.randomUUID();

        Task existingTask = new Task(
                taskId,
                "Old Title",
                "Old Description",
                null,
                TaskStatus.OPEN,
                HIGH,
                Instant.now(),
                Instant.now()
        );

        UpdateTaskRequest request = new UpdateTaskRequest(
                "New Title",
                "New Description",
                null,
                TaskStatus.OPEN,
                HIGH
        );

        when(taskRepository.findById(taskId))
                .thenReturn(Optional.of(existingTask));

        when(taskRepository.save(existingTask))
                .thenReturn(existingTask);


        // Act
        Task result = taskServiceImpl.updateTask(
                taskId,
                request
        );


        // Assert
        assertNotNull(result);

        assertEquals(
                "New Title",
                result.getTitle()
        );

        assertEquals(
                "New Description",
                result.getDescription()
        );

        assertEquals(
                TaskStatus.OPEN,
                result.getStatus()
        );

        assertEquals(
                HIGH,
                result.getPriority()
        );


        // Verify
        verify(taskRepository)
                .findById(taskId);

        verify(taskRepository)
                .save(existingTask);
    }


    // UPDATE TASK - TASK NOT FOUND

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {

        // Arrange
        UUID taskId = UUID.randomUUID();

        UpdateTaskRequest request = new UpdateTaskRequest(
                "New Title",
                "New Description",
                null,
                TaskStatus.OPEN,
                HIGH
        );

        when(taskRepository.findById(taskId))
                .thenReturn(Optional.empty());


        // Act + Assert
        assertThrows(
                TaskNotFoundException.class,
                () -> taskServiceImpl.updateTask(
                        taskId,
                        request
                )
        );


        // Verify
        verify(taskRepository)
                .findById(taskId);

        // save() should NOT be called
        verify(
                taskRepository,
                never()
        ).save(any(Task.class));
    }


    // DELETE TASK

    @Test
    void shouldDeleteTask() {

        // Arrange
        UUID taskId = UUID.randomUUID();


        // Act
        taskServiceImpl.deteteTask(taskId);


        // Assert / Verify
        verify(taskRepository)
                .deleteById(taskId);
    }


}
