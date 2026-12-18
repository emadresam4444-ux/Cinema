package com.example.cinema.service;

import java.util.List;
import java.util.UUID;

import com.example.cinema.dto.HallRequest;
import com.example.cinema.dto.HallResponse;
import com.example.cinema.entity.Hall;
import com.example.cinema.exception.ConflictException;
import com.example.cinema.exception.NotFoundException;
import com.example.cinema.repository.HallRepository;
import com.example.cinema.repository.ShowtimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HallService {

    private final HallRepository hallRepository;
    private final ShowtimeRepository showtimeRepository;

    public HallService(HallRepository hallRepository, ShowtimeRepository showtimeRepository) {
        this.hallRepository = hallRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Transactional(readOnly = true)
    public List<HallResponse> findAll() {
        return hallRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public HallResponse findById(UUID id) {
        return toResponse(getHall(id));
    }

    @Transactional
    public HallResponse create(HallRequest request) {
        Hall hall = new Hall();
        updateFields(hall, request);
        return toResponse(hallRepository.save(hall));
    }

    @Transactional
    public HallResponse update(UUID id, HallRequest request) {
        Hall hall = getHall(id);
        updateFields(hall, request);
        return toResponse(hall);
    }

    @Transactional
    public void delete(UUID id) {
        Hall hall = getHall(id);
        if (showtimeRepository.existsByHallId(id)) {
            throw new ConflictException("Cannot delete hall " + id + " because it has showtimes");
        }
        hallRepository.delete(hall);
    }

    private Hall getHall(UUID id) {
        return hallRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Hall " + id + " was not found"));
    }

    private void updateFields(Hall hall, HallRequest request) {
        hall.setName(request.name());
        hall.setSeats(request.seats());
    }

    private HallResponse toResponse(Hall hall) {
        return new HallResponse(hall.getId(), hall.getName(), hall.getSeats());
    }
}
