package com.example.cinema.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.example.cinema.dto.ShowtimeRequest;
import com.example.cinema.dto.ShowtimeResponse;
import com.example.cinema.entity.Hall;
import com.example.cinema.entity.Movie;
import com.example.cinema.entity.Showtime;
import com.example.cinema.exception.ConflictException;
import com.example.cinema.exception.NotFoundException;
import com.example.cinema.repository.HallRepository;
import com.example.cinema.repository.MovieRepository;
import com.example.cinema.repository.ShowtimeRepository;
import com.example.cinema.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShowtimeService {

    private final ShowtimeRepository showtimeRepository;
    private final MovieRepository movieRepository;
    private final HallRepository hallRepository;
    private final TicketRepository ticketRepository;

    public ShowtimeService(
            ShowtimeRepository showtimeRepository,
            MovieRepository movieRepository,
            HallRepository hallRepository,
            TicketRepository ticketRepository
    ) {
        this.showtimeRepository = showtimeRepository;
        this.movieRepository = movieRepository;
        this.hallRepository = hallRepository;
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public List<ShowtimeResponse> findAll() {
        return showtimeRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ShowtimeResponse findById(UUID id) {
        return toResponse(getShowtime(id));
    }

    @Transactional
    public ShowtimeResponse create(ShowtimeRequest request) {
        Movie movie = getMovie(request.movieId());
        Hall hall = getHall(request.hallId());
        checkHallTime(hall.getId(), request.startsAt());

        Showtime showtime = new Showtime();
        updateFields(showtime, request, movie, hall);
        return toResponse(showtimeRepository.save(showtime));
    }

    @Transactional
    public ShowtimeResponse update(UUID id, ShowtimeRequest request) {
        Showtime showtime = getShowtime(id);
        Movie movie = getMovie(request.movieId());
        Hall hall = getHall(request.hallId());
        checkHallTimeForUpdate(hall.getId(), request.startsAt(), id);
        checkHallCapacityWhenChanging(showtime, hall);

        updateFields(showtime, request, movie, hall);
        return toResponse(showtime);
    }

    @Transactional
    public void delete(UUID id) {
        Showtime showtime = getShowtime(id);
        if (ticketRepository.existsByShowtimeId(id)) {
            throw new ConflictException("Cannot delete showtime " + id + " because it has tickets");
        }
        showtimeRepository.delete(showtime);
    }

    @Transactional(readOnly = true)
    public List<ShowtimeResponse> findByMovieId(UUID movieId) {
        getMovie(movieId);
        return showtimeRepository.findByMovieId(movieId).stream().map(this::toResponse).toList();
    }

    private Showtime getShowtime(UUID id) {
        return showtimeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Showtime " + id + " was not found"));
    }

    private Movie getMovie(UUID id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie " + id + " was not found"));
    }

    private Hall getHall(UUID id) {
        return hallRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Hall " + id + " was not found"));
    }

    private void checkHallTime(UUID hallId, LocalDateTime startsAt) {
        if (showtimeRepository.existsByHallIdAndStartsAt(hallId, startsAt)) {
            throw new ConflictException("Hall " + hallId + " already has a showtime at " + startsAt);
        }
    }

    private void checkHallTimeForUpdate(UUID hallId, LocalDateTime startsAt, UUID showtimeId) {
        if (showtimeRepository.existsByHallIdAndStartsAtAndIdNot(hallId, startsAt, showtimeId)) {
            throw new ConflictException("Hall " + hallId + " already has a showtime at " + startsAt);
        }
    }

    private void checkHallCapacityWhenChanging(Showtime showtime, Hall newHall) {
        boolean hallChanged = !showtime.getHall().getId().equals(newHall.getId());
        long ticketCount = ticketRepository.countByShowtimeId(showtime.getId());
        if (hallChanged && ticketCount > newHall.getSeats()) {
            throw new ConflictException("The new hall does not have enough seats for existing tickets");
        }
    }

    private void updateFields(Showtime showtime, ShowtimeRequest request, Movie movie, Hall hall) {
        showtime.setMovie(movie);
        showtime.setHall(hall);
        showtime.setStartsAt(request.startsAt());
        showtime.setPrice(request.price());
    }

    private ShowtimeResponse toResponse(Showtime showtime) {
        long bookedSeats = ticketRepository.countByShowtimeId(showtime.getId());
        int availableSeats = showtime.getHall().getSeats() - (int) bookedSeats;
        return new ShowtimeResponse(
                showtime.getId(),
                showtime.getMovie().getId(),
                showtime.getHall().getId(),
                showtime.getStartsAt(),
                showtime.getPrice(),
                availableSeats
        );
    }
}
