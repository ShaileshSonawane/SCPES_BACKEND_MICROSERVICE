package com.scpes.student.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public record StudentDirectRegisterRequest(
        UUID userId,
        @NotBlank(message = "Student name is required")
        String name,
        @NotBlank(message = "Roll number is required")
        String rollNo,
        String branch,
        String batch,
        Integer passoutYear,
        String phone
) {}
