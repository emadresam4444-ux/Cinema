package com.example.cinema.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cinema.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    boolean existsByShowtimeId(UUID showtimeId);

    boolean existsByShowtimeIdAndSeat(UUID showtimeId, String seat);

    boolean existsByShowtimeIdAndSeatAndIdNot(UUID showtimeId, String seat, UUID id);

    long countByShowtimeId(UUID showtimeId);

    List<Ticket> findByShowtimeId(UUID showtimeId);
}
