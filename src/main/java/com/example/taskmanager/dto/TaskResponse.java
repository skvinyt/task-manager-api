package com.example.taskmanager.dto;

import java.time.OffsetDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        String status,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}