package com.example.Task.App.with.spring.boot.domain;


import com.example.Task.App.with.spring.boot.domain.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority
) {
}
