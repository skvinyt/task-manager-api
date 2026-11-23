package com.example.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @NotBlank(message = "Title must not be blank")
        @Size(max = 255)
        String title,

        @Size(max = 5000)
        String description,

        @NotBlank(message = "Status must not be blank")
        @Size(max = 20)
        String status
) {}