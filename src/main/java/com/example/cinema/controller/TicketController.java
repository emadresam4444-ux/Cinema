package com.example.cinema.controller;

import java.util.UUID;

import com.example.cinema.dto.SeatChangeRequest;
import com.example.cinema.dto.TicketRequest;
import com.example.cinema.dto.TicketResponse;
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
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<TicketResponse> book(@Valid @RequestBody TicketRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.book(request));
    }

    @GetMapping("/{id}")
    public TicketResponse findById(@PathVariable UUID id) {
        return ticketService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable UUID id) {
        ticketService.cancel(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/seat")
    public TicketResponse changeSeat(@PathVariable UUID id, @Valid @RequestBody SeatChangeRequest request) {
        return ticketService.changeSeat(id, request);
    }
}
