package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.jordisem3.jordisemester3.DataLayer.TicketRepository;
import org.jordisem3.jordisemester3.Dtos.TicketDto;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
            throw new IllegalArgumentException("Cinema Room Movie ID cannot be null or empty");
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
        Long userIdLong = Long.parseLong(userId);
        List<TicketEntity> tickets = ticketRepository.findByUserId(userIdLong);
        System.out.println("Retrieved Ticket Entities: " + tickets); // Debug

        List<TicketDto> ticketDtos = tickets.stream()
                .map(ticket -> new TicketDto(
                        ticket.getId(),
                        ticket.getUserId(),
                        ticket.getCinemaRoomMovieId(),
                        ticket.getMovieId(),
                        ticket.getSeatNumber(),
                        ticket.getPurchaseTime(),
                        ticket.getPrice()
                ))
                .collect(Collectors.toList());

        System.out.println("Mapped Ticket DTOs: " + ticketDtos); // Debug
        // Debug
        return ticketDtos;
    }
    public Double getTotalSalesInLastQuarter() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startDate = now.minusMonths(3);
        return ticketRepository.getTotalSalesInPeriod(startDate, now);
    }
    @Override
    public Map<String, Double> getMonthlySalesInLastQuarter() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startDate = now.minusMonths(3);

        List<Object[]> results = ticketRepository.getMonthlySalesInPeriod(startDate, now);
        Map<String, Double> salesData = new HashMap<>();

        for (Object[] row : results) {
            Integer month = (Integer) row[0];
            Double totalSales = (Double) row[1];
            salesData.put(Month.of(month).name(), totalSales);
        }
        return salesData;
    }




}