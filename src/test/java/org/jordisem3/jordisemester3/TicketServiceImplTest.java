package org.jordisem3.jordisemester3;


import org.jordisem3.jordisemester3.DataLayer.TicketRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.TicketRepo;
import org.jordisem3.jordisemester3.Dtos.TicketDto;
import org.jordisem3.jordisemester3.LogicLayer.Services.TicketServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceImplTest {

    @Mock
    private TicketRepository ticketRepo; // Mocking TicketRepo interface

    @InjectMocks
    private TicketServiceImpl ticketService; // Inject mocked dependencies

    private TicketEntity sampleTicketEntity;
    private TicketDto sampleTicketDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Sample TicketEntity and TicketDto data
        sampleTicketEntity = TicketEntity.builder()
                .id(1L)
                .userId(1L)
                .cinemaRoomMovieId(100L)
                .movieId("M123")
                .seatNumber("A1")
                .purchaseTime(LocalDateTime.now())
                .price(10.0)
                .build();

        sampleTicketDto = new TicketDto(
                1L,
                1L,
                100L,
                "M123",
                "A1",
                LocalDateTime.now(),
                10.0
        );
    }

    // HAPPY FLOW: Ticket booking succeeds when valid data is provided
    @Test
    void bookTicket_ValidTicket_Success() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";
        double price = 10.0;

        // Simulate behavior of the repository method
        when(ticketRepo.existsByCinemaRoomMovieIdAndSeatNumber(cinemaRoomMovieId, seatNumber)).thenReturn(false);
        when(ticketRepo.save(any(TicketEntity.class))).thenReturn(sampleTicketEntity);

        // Act
        TicketDto result = ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, price);

        // Assert
        assertNotNull(result);
        assertEquals(sampleTicketDto.getId(), result.getId());
        assertEquals(sampleTicketDto.getUserId(), result.getUserId());
        assertEquals(sampleTicketDto.getCinemaRoomMovieId(), result.getCinemaRoomMovieId());
        assertEquals(sampleTicketDto.getSeatNumber(), result.getSeatNumber());
        assertEquals(sampleTicketDto.getPrice(), result.getPrice(), 0.01);

        // Verify that repository method was called
        verify(ticketRepo).existsByCinemaRoomMovieIdAndSeatNumber(cinemaRoomMovieId, seatNumber);
        verify(ticketRepo).save(any(TicketEntity.class));
    }

    // NOT HAPPY FLOW: Null or invalid user ID
    @Test
    void bookTicket_NullUserId_ThrowsException() {
        // Arrange
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";
        double price = 10.0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(null, cinemaRoomMovieId, movieId, seatNumber, price));
        assertEquals("User ID cannot be null or empty", exception.getMessage());
    }

    // NOT HAPPY FLOW: Null CinemaRoomMovieId
    @Test
    void bookTicket_NullCinemaRoomMovieId_ThrowsException() {
        // Arrange
        String userId = "1";
        String movieId = "M123";
        String seatNumber = "A1";
        double price = 10.0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(userId, null, movieId, seatNumber, price));
        assertEquals("Cinema Room Movie ID cannot be null or empty", exception.getMessage());
    }

    // NOT HAPPY FLOW: Null Movie ID
    @Test
    void bookTicket_NullMovieId_ThrowsException() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String seatNumber = "A1";
        double price = 10.0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, null, seatNumber, price));
        assertEquals("Movie ID cannot be null or empty", exception.getMessage());
    }

    // NOT HAPPY FLOW: Null Seat Number
    @Test
    void bookTicket_NullSeatNumber_ThrowsException() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        double price = 10.0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, null, price));
        assertEquals("Seat number cannot be null or empty", exception.getMessage());
    }

    // NOT HAPPY FLOW: Invalid Price (Zero or Negative)
    @Test
    void bookTicket_PriceZeroOrNegative_ThrowsException() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, 0.0));
        assertEquals("Price must be greater than zero", exception.getMessage());

        // Act & Assert (testing a negative price)
        exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, -1.0));
        assertEquals("Price must be greater than zero", exception.getMessage());
    }

    // NOT HAPPY FLOW: Seat already booked
    @Test
    void bookTicket_SeatAlreadyBooked_ThrowsException() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";
        double price = 10.0;

        // Simulate seat already booked
        when(ticketRepo.existsByCinemaRoomMovieIdAndSeatNumber(cinemaRoomMovieId, seatNumber)).thenReturn(true);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, price));
        assertEquals("Seat already booked!", exception.getMessage());
    }
    @Test
    void getUserTickets_ValidUserId_ReturnsTicketList() {
        // Arrange
        String userId = "1";
        TicketEntity ticketEntity = TicketEntity.builder()
                .id(1L)
                .userId(1L)
                .cinemaRoomMovieId(100L)
                .movieId("M123")
                .seatNumber("A1")
                .purchaseTime(LocalDateTime.now())
                .price(10.0)
                .build();
        when(ticketRepo.findByUserId(1L)).thenReturn(List.of(ticketEntity));

        // Act
        List<TicketDto> result = ticketService.getUserTickets(userId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        TicketDto ticketDto = result.get(0);
        assertEquals(ticketEntity.getId(), ticketDto.getId());
        assertEquals(ticketEntity.getUserId(), ticketDto.getUserId());
        assertEquals(ticketEntity.getCinemaRoomMovieId(), ticketDto.getCinemaRoomMovieId());
        assertEquals(ticketEntity.getMovieId(), ticketDto.getMovieId());
        assertEquals(ticketEntity.getSeatNumber(), ticketDto.getSeatNumber());
        assertEquals(ticketEntity.getPrice(), ticketDto.getPrice(), 0.01);
    }
    @Test
    void getTotalSalesInLastQuarter_ValidPeriod_ReturnsTotalSales() {
        // Arrange
        LocalDateTime startDate = LocalDateTime.now().minusMonths(3);
        LocalDateTime endDate = LocalDateTime.now();
        Double expectedSales = 150.0;
        when(ticketRepo.getTotalSalesInPeriod(startDate, endDate)).thenReturn(expectedSales);

        // Act
        Double result = ticketService.getTotalSalesInLastQuarter();

        // Assert
        assertNotNull(result);
        assertEquals(expectedSales, result, 0.01);
    }

    @Test
    void bookTicket_MissingFields_ThrowsException() {
        // Test with null movieId
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket("1", 100L, null, "A1", 10.0));
        assertEquals("Movie ID cannot be null or empty", exception.getMessage());

        // Test with negative price
        exception = assertThrows(IllegalArgumentException.class, () ->
                ticketService.bookTicket("1", 100L, "M123", "A1", -1.0));
        assertEquals("Price must be greater than zero", exception.getMessage());
    }
    @Test
    void bookTicket_ExistingTicket_ThrowsException() {
        // Arrange
        String userId = "1";
        Long cinemaRoomMovieId = 100L;
        String movieId = "M123";
        String seatNumber = "A1";
        double price = 10.0;

        // Simulate that the ticket already exists
        when(ticketRepo.existsByCinemaRoomMovieIdAndSeatNumber(cinemaRoomMovieId, seatNumber)).thenReturn(true);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                ticketService.bookTicket(userId, cinemaRoomMovieId, movieId, seatNumber, price));
        assertEquals("Seat already booked!", exception.getMessage());
    }

}