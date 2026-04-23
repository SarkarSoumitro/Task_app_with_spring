package com.example.Task.App.with.spring.boot.mapper;

import com.example.Task.App.with.spring.boot.domain.CreateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.dto.CreateTaskRequestDto;
import com.example.Task.App.with.spring.boot.domain.dto.TaskDto;
import com.example.Task.App.with.spring.boot.domain.entity.Task;

public interface TaskMapper {
    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    TaskDto toDto(Task task);
}
