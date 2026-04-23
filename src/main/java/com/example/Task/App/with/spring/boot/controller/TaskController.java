package com.example.Task.App.with.spring.boot.controller;

import com.example.Task.App.with.spring.boot.domain.CreateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.UpdateTaskRequest;
import com.example.Task.App.with.spring.boot.domain.dto.CreateTaskRequestDto;
import com.example.Task.App.with.spring.boot.domain.dto.TaskDto;
import com.example.Task.App.with.spring.boot.domain.dto.UpdateTaskRequestDto;
import com.example.Task.App.with.spring.boot.domain.entity.Task;
import com.example.Task.App.with.spring.boot.mapper.TaskMapper;
import com.example.Task.App.with.spring.boot.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private  final TaskService taskService;
    private  final TaskMapper taskMapper;


    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskDto> createTask(@Valid @RequestBody CreateTaskRequestDto createTaskRequestDto){
       CreateTaskRequest createTaskRequest= taskMapper.fromDto(createTaskRequestDto);
       Task task = taskService.createTask(createTaskRequest);
       TaskDto createdTaskDto =  taskMapper.toDto(task);
       return new ResponseEntity<>(createdTaskDto, HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> listTasks(){
        List<Task> tasks = taskService.listTask();

       List<TaskDto> taskDtos= tasks.stream().map(taskMapper::toDto).toList();

       return  ResponseEntity.ok(taskDtos);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskDto> updateTask(
            @PathVariable UUID taskId,
             @Valid @RequestBody UpdateTaskRequestDto updateTaskRequestDto){

       UpdateTaskRequest updateTaskRequest= taskMapper.fromDto(updateTaskRequestDto);
      Task task =  taskService.updateTask(taskId,updateTaskRequest);
      TaskDto taskDto = taskMapper.toDto(task);
      return ResponseEntity.ok(taskDto);

    }


    @DeleteMapping("/{taskId}")
    public ResponseEntity<TaskDto> deleteTask(@PathVariable UUID taskId){
        taskService.deteteTask(taskId);
        return  new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
}
