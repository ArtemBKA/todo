package com.bka.todo.controller;

import com.bka.todo.domain.model.TaskStatus;
import com.bka.todo.dto.TaskRequestDto;
import com.bka.todo.dto.TaskResponseDto;
import com.bka.todo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto dto) {
        TaskResponseDto created =taskService.save(dto);
        System.out.println("created");
        return ResponseEntity
                .created(URI.create("/api/tasks/" + created.getId()))
                .body(created);
    }

    @GetMapping("/{id}")
    public TaskResponseDto getTask(@PathVariable Long id) {
        System.out.println("getTask");
        return taskService.getTask(id);
    }

    @GetMapping
    public Page<TaskResponseDto> getAll(
            @RequestParam(required = false) TaskStatus status,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        System.out.println("getAll");
        return taskService.getAll(status, pageable);
    }

    @PutMapping("/{id}")
    public TaskResponseDto updateTask(@RequestBody TaskRequestDto dto , @PathVariable Long id) {
        System.out.println("updateTask");
        return taskService.update(dto, id);
    }

    @PatchMapping("/{id}/status")
    public TaskResponseDto updateStatus(@PathVariable Long id, @RequestParam(required = false) TaskStatus status) {
        System.out.println("updateStatus");
        return taskService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        System.out.println("deleteTask");
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
