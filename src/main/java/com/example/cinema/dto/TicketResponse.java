package com.example.cinema.dto;

import java.time.LocalDateTime;

public record TicketResponse(
        Long id,
        Long showtimeId,
        String seat,
        String customerName,
        LocalDateTime bookedAt
) {
}
