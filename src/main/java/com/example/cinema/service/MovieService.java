package com.example.cinema.service;

import java.util.List;
import java.util.UUID;

import com.example.cinema.dto.MovieRequest;
import com.example.cinema.dto.MovieResponse;
import com.example.cinema.entity.Movie;
import com.example.cinema.exception.ConflictException;
import com.example.cinema.exception.NotFoundException;
import com.example.cinema.repository.MovieRepository;
import com.example.cinema.repository.ShowtimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository;

    public MovieService(MovieRepository movieRepository, ShowtimeRepository showtimeRepository) {
        this.movieRepository = movieRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Transactional(readOnly = true)
    public List<MovieResponse> findAll() {
        return movieRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse findById(UUID id) {
        return toResponse(getMovie(id));
    }

    @Transactional
    public MovieResponse create(MovieRequest request) {
        Movie movie = new Movie();
        updateFields(movie, request);
        return toResponse(movieRepository.save(movie));
    }

    @Transactional
    public MovieResponse update(UUID id, MovieRequest request) {
        Movie movie = getMovie(id);
        updateFields(movie, request);
        return toResponse(movie);
    }

    @Transactional
    public void delete(UUID id) {
        Movie movie = getMovie(id);
        if (showtimeRepository.existsByMovieId(id)) {
            throw new ConflictException("Cannot delete movie " + id + " because it has showtimes");
        }
        movieRepository.delete(movie);
    }

    private Movie getMovie(UUID id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie " + id + " was not found"));
    }

    private void updateFields(Movie movie, MovieRequest request) {
        movie.setTitle(request.title());
        movie.setMinutes(request.minutes());
        movie.setRating(request.rating());
    }

    private MovieResponse toResponse(Movie movie) {
        return new MovieResponse(movie.getId(), movie.getTitle(), movie.getMinutes(), movie.getRating());
    }
}
