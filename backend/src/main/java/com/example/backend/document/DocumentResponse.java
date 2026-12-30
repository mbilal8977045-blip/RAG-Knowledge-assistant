package com.example.backend.document;

import java.time.Instant;
import java.util.UUID;


public record DocumentResponse(
        UUID id,
        String title,
        String content,
        Instant createdAt
) {}