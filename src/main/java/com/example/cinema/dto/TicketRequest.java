package com.example.cinema.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TicketRequest(
        @NotNull(message = "is required")
        UUID showtimeId,

        @NotBlank(message = "must not be blank")
        @Pattern(regexp = "^[A-Za-z][0-9]{1,4}$", message = "must be one letter followed by 1 to 4 digits")
        String seat,

        @NotBlank(message = "must not be blank")
        @Size(max = 255, message = "must be at most 255 characters")
        String customerName
) {
}
