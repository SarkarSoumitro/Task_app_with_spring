package com.example.Task.App.with.spring.boot.service;

import com.example.Task.App.with.spring.boot.domain.CreateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.UpdateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    Task createTask(CreateTaskRequest request);
    List<Task>  listTask();
    Task updateTask(UUID taskid, UpdateTaskRequest request);
    void deteteTask(UUID taskId);
}
