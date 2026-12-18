package com.example.cinema.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record TicketResponse(
        UUID id,
        UUID showtimeId,
        String seat,
        String customerName,
        LocalDateTime bookedAt
) {
}
