package com.example.cinema.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ShowtimeResponse(
        UUID id,
        UUID movieId,
        UUID hallId,
        LocalDateTime startsAt,
        Integer price,
        Integer availableSeats
) {
}
