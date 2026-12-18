package com.example.cinema.controller;

import java.util.List;
import java.util.UUID;

import com.example.cinema.dto.HallRequest;
import com.example.cinema.dto.HallResponse;
import com.example.cinema.service.HallService;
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
@RequestMapping("/api/halls")
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }

    @GetMapping
    public List<HallResponse> findAll() {
        return hallService.findAll();
    }

    @GetMapping("/{id}")
    public HallResponse findById(@PathVariable UUID id) {
        return hallService.findById(id);
    }

    @PostMapping
    public ResponseEntity<HallResponse> create(@Valid @RequestBody HallRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hallService.create(request));
    }

    @PutMapping("/{id}")
    public HallResponse update(@PathVariable UUID id, @Valid @RequestBody HallRequest request) {
        return hallService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        hallService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
