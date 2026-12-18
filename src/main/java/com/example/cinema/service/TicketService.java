package com.example.cinema.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import com.example.cinema.dto.SeatChangeRequest;
import com.example.cinema.dto.TicketRequest;
import com.example.cinema.dto.TicketResponse;
import com.example.cinema.entity.Showtime;
import com.example.cinema.entity.Ticket;
import com.example.cinema.exception.ConflictException;
import com.example.cinema.exception.NotFoundException;
import com.example.cinema.repository.ShowtimeRepository;
import com.example.cinema.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final ShowtimeRepository showtimeRepository;

    public TicketService(TicketRepository ticketRepository, ShowtimeRepository showtimeRepository) {
        this.ticketRepository = ticketRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Transactional
    public TicketResponse book(TicketRequest request) {
        Showtime showtime = getShowtime(request.showtimeId());
        String seat = normalizeSeat(request.seat());
        checkSeatAvailable(showtime.getId(), seat);
        checkCapacity(showtime);

        Ticket ticket = new Ticket();
        ticket.setShowtime(showtime);
        ticket.setSeat(seat);
        ticket.setCustomerName(request.customerName());
        ticket.setBookedAt(LocalDateTime.now());
        return toResponse(ticketRepository.save(ticket));
    }

    @Transactional(readOnly = true)
    public TicketResponse findById(UUID id) {
        return toResponse(getTicket(id));
    }

    @Transactional
    public void cancel(UUID id) {
        Ticket ticket = getTicket(id);
        checkShowtimeHasNotStarted(ticket.getShowtime());
        ticketRepository.delete(ticket);
    }

    @Transactional
    public TicketResponse changeSeat(UUID id, SeatChangeRequest request) {
        Ticket ticket = getTicket(id);
        Showtime showtime = ticket.getShowtime();
        checkShowtimeHasNotStarted(showtime);

        String seat = normalizeSeat(request.seat());
        if (ticketRepository.existsByShowtimeIdAndSeatAndIdNot(showtime.getId(), seat, id)) {
            throw new ConflictException("Seat " + seat + " is already booked for this showtime");
        }

        ticket.setSeat(seat);
        return toResponse(ticket);
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> findByShowtimeId(UUID showtimeId) {
        getShowtime(showtimeId);
        return ticketRepository.findByShowtimeId(showtimeId).stream().map(this::toResponse).toList();
    }

    private Ticket getTicket(UUID id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket " + id + " was not found"));
    }

    private Showtime getShowtime(UUID id) {
        return showtimeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Showtime " + id + " was not found"));
    }

    private void checkSeatAvailable(UUID showtimeId, String seat) {
        if (ticketRepository.existsByShowtimeIdAndSeat(showtimeId, seat)) {
            throw new ConflictException("Seat " + seat + " is already booked for this showtime");
        }
    }

    private void checkCapacity(Showtime showtime) {
        long ticketCount = ticketRepository.countByShowtimeId(showtime.getId());
        if (ticketCount >= showtime.getHall().getSeats()) {
            throw new ConflictException("Showtime " + showtime.getId() + " has no available seats");
        }
    }

    private void checkShowtimeHasNotStarted(Showtime showtime) {
        LocalDateTime startsAt = showtime.getStartsAt();
        if (startsAt != null && startsAt.isBefore(LocalDateTime.now())) {
            throw new ConflictException("Tickets cannot be changed after the showtime has started");
        }
    }

    private String normalizeSeat(String seat) {
        return seat.toUpperCase(Locale.ROOT);
    }

    private TicketResponse toResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getShowtime().getId(),
                ticket.getSeat(),
                ticket.getCustomerName(),
                ticket.getBookedAt()
        );
    }
}
