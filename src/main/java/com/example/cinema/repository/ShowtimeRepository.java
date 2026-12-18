package com.example.cinema.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cinema.entity.Showtime;

public interface ShowtimeRepository extends JpaRepository<Showtime, UUID> {

    boolean existsByMovieId(UUID movieId);

    boolean existsByHallId(UUID hallId);

    boolean existsByHallIdAndStartsAt(UUID hallId, LocalDateTime startsAt);

    boolean existsByHallIdAndStartsAtAndIdNot(UUID hallId, LocalDateTime startsAt, UUID id);

    List<Showtime> findByMovieId(UUID movieId);
}
