package com.scpes.identity.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Universal registration request supporting both student and recruiter sign-ups
 * without requiring any prior permissions.
 */
public record RegisterRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters long")
        String password,

        String name,
        String role,             // "STUDENT", "RECRUITER", etc. (defaults to STUDENT)
        String rollNo,
        String branch,
        Integer passoutYear,
        String phone,
        String companyName,
        String recruiterName,
        String sector,
        String website
) {}
