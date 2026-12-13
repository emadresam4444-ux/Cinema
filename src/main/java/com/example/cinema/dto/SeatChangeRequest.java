package com.example.cinema.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SeatChangeRequest(
        @NotBlank(message = "must not be blank")
        @Pattern(regexp = "^[A-Za-z][0-9]{1,4}$", message = "must be one letter followed by 1 to 4 digits")
        String seat
) {
}
