package com.example.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateTaskRequest(
        @NotBlank(message = "Title must not be blank")
        @Size(max = 255, message = "Title must not exceed 255 characters")
        String title,

        @Size(max = 5000, message = "Description must not exceed 5000 characters")
        String description,

        @Size(max = 20, message = "Status must not exceed 20 characters")
        @Pattern(regexp = "TODO|IN_PROGRESS|DONE",
                 message = "Status must be one of: TODO, IN_PROGRESS, DONE")
        String status
) {}
