package org.example.springbootdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SoftwareEngineerDto(
        Integer id,
        @NotBlank(message = "name is required")
        @Size(max = 255, message = "name must be at most 255 characters")
        String name,
        @NotBlank(message = "techStack is required")
        String techStack
) {}
