package com.example.cinema.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record MovieRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 255, message = "must be at most 255 characters")
        String title,

        @NotNull(message = "is required")
        @Min(value = 30, message = "must be between 30 and 300")
        @Max(value = 300, message = "must be between 30 and 300")
        Integer minutes,

        @NotBlank(message = "is required")
        @Pattern(regexp = "^(G|PG|PG-13|R)$", message = "must be one of G, PG, PG-13, R")
        String rating
) {
}
