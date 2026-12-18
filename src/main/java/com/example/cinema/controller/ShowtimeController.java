package com.example.cinema.controller;

import java.util.List;
import java.util.UUID;

import com.example.cinema.dto.ShowtimeRequest;
import com.example.cinema.dto.ShowtimeResponse;
import com.example.cinema.dto.TicketResponse;
import com.example.cinema.service.ShowtimeService;
import com.example.cinema.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/showtimes")
public class ShowtimeController {

    private final ShowtimeService showtimeService;
    private final TicketService ticketService;

    public ShowtimeController(ShowtimeService showtimeService, TicketService ticketService) {
        this.showtimeService = showtimeService;
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<ShowtimeResponse> findAll() {
        return showtimeService.findAll();
    }

    @GetMapping("/{id}")
    public ShowtimeResponse findById(@PathVariable UUID id) {
        return showtimeService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ShowtimeResponse> create(@Valid @RequestBody ShowtimeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(showtimeService.create(request));
    }

    @PutMapping("/{id}")
    public ShowtimeResponse update(@PathVariable UUID id, @Valid @RequestBody ShowtimeRequest request) {
        return showtimeService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        showtimeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/tickets")
    public List<TicketResponse> findTickets(@PathVariable UUID id) {
        return ticketService.findByShowtimeId(id);
    }
}
