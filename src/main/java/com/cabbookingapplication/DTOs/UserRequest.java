package com.cabbookingapplication.DTOs;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
public record UserRequest(
        @NotBlank String name,
        @NotBlank String gender,
        @Positive int age
) {}
