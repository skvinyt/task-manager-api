package com.example.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @NotBlank(message = "Title must not be blank")
        @Size(max = 255)
        String title,

        @Size(max = 5000)
        String description,

        @NotBlank(message = "Status must not be blank")
        @Size(max = 20)
        @Pattern(regexp = "TODO|IN_PROGRESS|DONE",
                 message = "Status must be one of: TODO, IN_PROGRESS, DONE")
        String status
) {}
