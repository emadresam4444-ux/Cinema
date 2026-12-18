package com.example.cinema.dto;

import java.util.UUID;

public record HallResponse(UUID id, String name, Integer seats) {
}
