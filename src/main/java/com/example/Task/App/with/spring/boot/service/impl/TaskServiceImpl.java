package com.example.Task.App.with.spring.boot.service.impl;

import com.example.Task.App.with.spring.boot.domain.CreateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.UpdateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.entity.Task;
import com.example.Task.App.with.spring.boot.domain.entity.TaskStatus;
import com.example.Task.App.with.spring.boot.exception.TaskNotFoundException;
import com.example.Task.App.with.spring.boot.repository.TaskRepository;
import com.example.Task.App.with.spring.boot.service.TaskService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

  private final   TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    @Override
    public Task createTask(CreateTaskRequest request) {
        Instant now = Instant.now();
        Task task = new Task(
                null,
                request.title(),
                request.description(),
                request.dueDate(),
                TaskStatus.OPEN,
                request.priority(),
                now,
                now
        );
       return taskRepository.save(
                task
        );
    }

    @Override
    public List<Task> listTask() {
        return taskRepository.findAll(Sort.by(Sort.Direction.ASC,"created"));
    }

    @Override
    public Task updateTask(UUID taskid, UpdateTaskRequest request) {
       Task task= taskRepository.findById(taskid).orElseThrow(()-> new TaskNotFoundException(taskid));
       task.setTitle(request.title());
       task.setDescription(request.description());
       task.setDueDate(request.dueDate());
       task.setStatus(request.status());
       task.setPriority(request.priority());

       return  taskRepository.save(task);
    }

    @Override
    public void deteteTask(UUID taskId) {
        taskRepository.deleteById(taskId);
    }
}
