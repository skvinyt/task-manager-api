package com.example.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UpdateStatusRequest(
        @NotBlank
        @Pattern(regexp = "TODO|IN_PROGRESS|DONE",
                 message = "Status must be one of: TODO, IN_PROGRESS, DONE")
        String status
) {}