package com.example.cinema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cinema.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    boolean existsByShowtimeId(Long showtimeId);

    boolean existsByShowtimeIdAndSeat(Long showtimeId, String seat);

    boolean existsByShowtimeIdAndSeatAndIdNot(Long showtimeId, String seat, Long id);

    long countByShowtimeId(Long showtimeId);

    List<Ticket> findByShowtimeId(Long showtimeId);
}
