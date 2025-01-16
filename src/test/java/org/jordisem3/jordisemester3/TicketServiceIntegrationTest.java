package org.jordisem3.jordisemester3;

import org.jordisem3.jordisemester3.DataLayer.TicketRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.jordisem3.jordisemester3.Dtos.TicketDto;
import org.jordisem3.jordisemester3.LogicLayer.Services.TicketServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class TicketServiceIntegrationTest {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private TicketServiceImpl ticketService;

    @BeforeEach
    void setUp() {
        ticketRepository.deleteAll(); // Ensure a clean state before each test
    }

    @Test
    void bookTicket_ValidRequest_TicketSaved() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";
        double price = 10.0;

        // Act
        TicketDto ticket = ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, price);

        // Assert
        assertNotNull(ticket);
        assertEquals(userId, ticket.getUserId().toString());
        assertEquals(cinemaRoomMovieId, ticket.getCinemaRoomMovieId());
        assertEquals(movieId, ticket.getMovieId());
        assertEquals(seatNumber, ticket.getSeatNumber());
        assertEquals(price, ticket.getPrice(), 0.01);

        // Verify data saved in the database
        List<TicketEntity> tickets = ticketRepository.findAll();
        assertEquals(1, tickets.size());
        assertEquals(seatNumber, tickets.get(0).getSeatNumber());
    }
    

    @Test
    void getUserTickets_ValidUserId_ReturnsTickets() {
        // Arrange
        String userId = "1";
        ticketService.bookTicket(userId, 100L, "M123", "A1", 10.0);
        ticketService.bookTicket(userId, 100L, "M124", "A2", 12.0);

        // Act
        List<TicketDto> tickets = ticketService.getUserTickets(userId);

        // Assert
        assertNotNull(tickets);
        assertEquals(2, tickets.size());
    }

    @Test
    void getUserTickets_InvalidUserId_ReturnsEmptyList() {
        // Act
        List<TicketDto> tickets = ticketService.getUserTickets("999");

        // Assert
        assertNotNull(tickets);
        assertTrue(tickets.isEmpty());
    }

    @Test
    void bookTicket_InvalidPrice_ThrowsException() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, 0.0));
        assertEquals("Price must be greater than zero", exception.getMessage());
    }
}
