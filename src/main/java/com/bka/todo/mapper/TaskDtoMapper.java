package com.bka.todo.mapper;

import com.bka.todo.dto.TaskRequestDto;
import com.bka.todo.dto.TaskResponseDto;
import com.bka.todo.domain.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskDtoMapper {

    public Task requestDtoToTask(TaskRequestDto dto) {
        return Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .build();
    }

    public TaskResponseDto toResponseDto(Task savedTask) {
        if (savedTask == null) {
            throw new RuntimeException("Task is null");
        }
        return TaskResponseDto.builder()
                .id(savedTask.getId())
                .title(savedTask.getTitle())
                .description(savedTask.getDescription())
                .status(savedTask.getStatus())
                .createdAt(savedTask.getCreatedAt())
                .updatedAt(savedTask.getUpdatedAt())
                .build();
    }
}
