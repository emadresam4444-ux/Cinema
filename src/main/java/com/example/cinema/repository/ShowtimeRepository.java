package com.example.cinema.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cinema.entity.Showtime;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {

    boolean existsByMovieId(Long movieId);

    boolean existsByHallId(Long hallId);

    boolean existsByHallIdAndStartsAt(Long hallId, LocalDateTime startsAt);

    boolean existsByHallIdAndStartsAtAndIdNot(Long hallId, LocalDateTime startsAt, Long id);

    List<Showtime> findByMovieId(Long movieId);
}
