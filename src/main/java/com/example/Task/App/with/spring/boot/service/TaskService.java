package com.example.Task.App.with.spring.boot.service;

import com.example.Task.App.with.spring.boot.domain.CreateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.entity.Task;

import java.util.List;

public interface TaskService {
    Task createTask(CreateTaskRequest request);
    List<Task>  listTask();
}
