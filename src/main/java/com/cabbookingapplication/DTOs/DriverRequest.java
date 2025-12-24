package com.cabbookingapplication.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record DriverRequest(
        @NotBlank String name,
        @NotBlank String gender,
        @Positive int age,
        @NotBlank String vehicleModel,
        @NotBlank String vehicleNumber,
        int x,
        int y
) {}
