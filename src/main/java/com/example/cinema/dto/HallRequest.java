package com.example.cinema.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HallRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 30, message = "must be at most 30 characters")
        String name,

        @NotNull(message = "is required")
        @Min(value = 10, message = "must be between 10 and 500")
        @Max(value = 500, message = "must be between 10 and 500")
        Integer seats
) {
}
