package com.example.cinema.dto;

import java.util.UUID;

public record MovieResponse(UUID id, String title, Integer minutes, String rating) {
}
