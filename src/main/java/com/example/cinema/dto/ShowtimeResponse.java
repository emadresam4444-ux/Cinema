package com.example.cinema.dto;

import java.time.LocalDateTime;

public record ShowtimeResponse(
        Long id,
        Long movieId,
        Long hallId,
        LocalDateTime startsAt,
        Integer price,
        Integer availableSeats
) {
}
