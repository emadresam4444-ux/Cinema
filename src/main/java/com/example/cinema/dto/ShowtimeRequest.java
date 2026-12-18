package com.example.cinema.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ShowtimeRequest(
        @NotNull(message = "is required")
        UUID movieId,

        @NotNull(message = "is required")
        UUID hallId,

        @NotNull(message = "is required")
        @Future(message = "must be in the future")
        LocalDateTime startsAt,

        @NotNull(message = "is required")
        @Positive(message = "must be greater than 0")
        Integer price
) {
}
