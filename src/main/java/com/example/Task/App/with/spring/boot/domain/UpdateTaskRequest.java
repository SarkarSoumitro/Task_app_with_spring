package com.example.Task.App.with.spring.boot.domain;

import com.example.Task.App.with.spring.boot.domain.entity.TaskPriority;
import com.example.Task.App.with.spring.boot.domain.entity.TaskStatus;
import jdk.jshell.Snippet;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {
}
