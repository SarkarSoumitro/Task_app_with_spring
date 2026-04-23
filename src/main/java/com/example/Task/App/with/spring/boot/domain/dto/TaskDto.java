package com.example.Task.App.with.spring.boot.domain.dto;

import com.example.Task.App.with.spring.boot.domain.entity.TaskPriority;
import com.example.Task.App.with.spring.boot.domain.entity.TaskStatus;

import java.time.LocalDate;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status

) {
}
