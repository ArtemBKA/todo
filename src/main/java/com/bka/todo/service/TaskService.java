package com.bka.todo.service;

import com.bka.todo.domain.model.TaskStatus;
import com.bka.todo.dto.TaskRequestDto;
import com.bka.todo.dto.TaskResponseDto;
import com.bka.todo.domain.entity.Task;
import com.bka.todo.exception.TaskNotFoundException;
import com.bka.todo.mapper.TaskDtoMapper;
import com.bka.todo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@Transactional
public class TaskService {
    private final TaskRepository repository;
    private final TaskDtoMapper mapper;

    @Autowired
    public TaskService(TaskRepository repository, TaskDtoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public TaskResponseDto save(TaskRequestDto dto) {
        Task task = mapper.requestDtoToTask(dto);
        if (task.getStatus() == null) {
            task.setStatus(TaskStatus.PENDING);
        }
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        Task savedTask = repository.save(task);
        return mapper.toResponseDto(savedTask);
    }

    @Transactional(readOnly = true)
    public TaskResponseDto getTask(Long id) {
        Task task = findTaskOrThrow(id);
        return mapper.toResponseDto(task);
    }

    @Transactional(readOnly = true)
    public Page<TaskResponseDto> getAll(TaskStatus status, Pageable pageable) {
        if (status == null) {
            return repository.findAll(pageable).map(mapper::toResponseDto);
        }
        return repository.findAllByStatus(status, pageable).map(mapper::toResponseDto);
    }

    public TaskResponseDto update(TaskRequestDto dto, Long id) {
        Task task = findTaskOrThrow(id);
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setUpdatedAt(LocalDateTime.now());
        repository.save(task);
        return mapper.toResponseDto(task);
    }

    public TaskResponseDto updateStatus(Long id, TaskStatus status) {
        Task task = findTaskOrThrow(id);
        task.setStatus(status);
        repository.save(task);
        return mapper.toResponseDto(task);
    }

    public void delete(Long id) {
        Task task = findTaskOrThrow(id);
        repository.delete(task);
    }

    private Task findTaskOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found with id:" +  id));
    }
}
