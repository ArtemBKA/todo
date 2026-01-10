package com.bka.todo.exception;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class TaskNotFoundException extends RuntimeException {
    private String message;

}
