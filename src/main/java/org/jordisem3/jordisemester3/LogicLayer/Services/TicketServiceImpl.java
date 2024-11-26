package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.jordisem3.jordisemester3.DataLayer.TicketRepository;
import org.jordisem3.jordisemester3.Dtos.TicketDto;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Override
    public TicketDto bookTicket(String userId, Long cinemaRoomMovieId, String movieId, String seatNumber, double price) {
        // Validate input and ensure seat isn't double-booked (implement check in repository)
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (cinemaRoomMovieId == null) {
            throw new IllegalArgumentException("Cinema Room Movie ID cannot be null");
        }
        if (movieId == null || movieId.isEmpty()) {
            throw new IllegalArgumentException("Movie ID cannot be null or empty");
        }
        if (seatNumber == null || seatNumber.isEmpty()) {
            throw new IllegalArgumentException("Seat number cannot be null or empty");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        if (ticketRepository.existsByCinemaRoomMovieIdAndSeatNumber(cinemaRoomMovieId, seatNumber)) {
            throw new RuntimeException("Seat already booked!");
        }

        TicketEntity ticket = TicketEntity.builder()
                .userId(Long.parseLong(userId))
                .cinemaRoomMovieId(cinemaRoomMovieId)
                .movieId(movieId) // Add movieId here
                .seatNumber(seatNumber)
                .purchaseTime(LocalDateTime.now())
                .price(price)
                .build();

        TicketEntity savedTicket = ticketRepository.save(ticket);

        return new TicketDto(
                savedTicket.getId(),
                savedTicket.getUserId(),
                savedTicket.getCinemaRoomMovieId(),
                savedTicket.getMovieId(), // Include movieId in the DTO
                savedTicket.getSeatNumber(),
                savedTicket.getPurchaseTime(),
                savedTicket.getPrice()
        );
    }

    @Override
    public List<TicketDto> getUserTickets(String userId) {
        return ticketRepository.findByUserId(Long.parseLong(userId)).stream()
                .map(ticket -> new TicketDto(
                        ticket.getId(),
                        ticket.getUserId(),
                        ticket.getCinemaRoomMovieId(),
                        ticket.getMovieId(), // Include movieId in the DTO mapping
                        ticket.getSeatNumber(),
                        ticket.getPurchaseTime(),
                        ticket.getPrice()
                ))
                .collect(Collectors.toList());
    }
}