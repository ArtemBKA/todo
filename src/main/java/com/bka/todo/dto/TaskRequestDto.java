package com.bka.todo.dto;

import com.bka.todo.domain.model.TaskStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class TaskRequestDto {
    @NotBlank(message = "Title cannot be empty")
    @Size(min = 1, max = 255)
    private String title;

    @Size(max = 1000, message = "Description size should less than 1000 symbols")
    private String description;

    @NotNull
    private TaskStatus status;

}
