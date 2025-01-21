package org.jordisem3.jordisemester3.Unit;

import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomRepo;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.MovieRepo;
import org.jordisem3.jordisemester3.DataLayer.CinemaRoomMovieAssignmentRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomServiceImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.server.ResponseStatusException;
import java.util.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CinemaRoomServiceTest {

    @Mock
    private CinemaRoomRepo cinemaRoomRepo;

    @Mock
    private MovieRepo movieRepo;

    @Mock
    private CinemaRoomMovieAssignmentRepository assignmentRepo;

    @InjectMocks
    private CinemaRoomServiceImp cinemaRoomService;

    private CinemaRoomEntity sampleCinemaRoomEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        sampleCinemaRoomEntity = CinemaRoomEntity.builder()
                .id(1L)
                .roomName("Room 1")
                .seatingCapacity(100)
                .build();
    }

    @Test
    void getAllCinemaRooms_ShouldReturnRooms() {
        // Arrange
        when(cinemaRoomRepo.findAll()).thenReturn(List.of(sampleCinemaRoomEntity));

        // Act
        List<CinemaRoom> rooms = cinemaRoomService.getAllCinemaRooms();

        // Assert
        assertNotNull(rooms);
        assertEquals(1, rooms.size());
        assertEquals("Room 1", rooms.get(0).getRoomName());
        verify(cinemaRoomRepo).findAll();
    }

    @Test
    void addCinemaRoom_ValidInput_ShouldReturnRoom() {
        // Arrange
        CinemaRoom newRoom = new CinemaRoom(null, "Room 1", 100);
        when(cinemaRoomRepo.save(any(CinemaRoomEntity.class))).thenReturn(sampleCinemaRoomEntity);

        // Act
        CinemaRoom addedRoom = cinemaRoomService.addCinemaRoom(newRoom);

        // Assert
        assertNotNull(addedRoom);
        assertEquals("Room 1", addedRoom.getRoomName());
        assertEquals(100, addedRoom.getSeatingCapacity());
        verify(cinemaRoomRepo).save(any(CinemaRoomEntity.class));
    }

    @Test
    void addCinemaRoom_InvalidRoomName_ShouldThrowException() {
        // Arrange
        CinemaRoom newRoom = new CinemaRoom(null, "", 100);

        // Act & Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> cinemaRoomService.addCinemaRoom(newRoom));
        assertEquals("400 BAD_REQUEST \"Room name is required\"", exception.getMessage());
    }

    @Test
    void assignMovieToRoom_ValidAssignment_ShouldReturnTrue() {
        // Arrange
        LocalDate date = LocalDate.of(2024, 11, 24);
        LocalTime time = LocalTime.of(18, 0);

        // Create a MovieEntity with correct constructor
        Date releaseDate = new Date(); // Mock release date for the movie
        MovieEntity movie = new MovieEntity(
                "M123",           // Movie ID
                "Test Movie",     // Title
                "Director",       // Director
                releaseDate,      // Release date
                120,              // Duration in minutes
                "Genre",          // Genre
                "Rating",         // Rating
                "Description"     // Description
        );

        when(cinemaRoomRepo.findById(1L)).thenReturn(Optional.of(sampleCinemaRoomEntity));
        when(movieRepo.findById("M123")).thenReturn(Optional.of(movie));
        when(assignmentRepo.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                sampleCinemaRoomEntity, movie, date, time)).thenReturn(false);

        // Act
        boolean result = cinemaRoomService.assignMovieToRoom("1", "M123", date, time);

        // Assert
        assertTrue(result);
        verify(cinemaRoomRepo).findById(1L);
        verify(movieRepo).findById("M123");
        verify(assignmentRepo).save(any());
    }

    @Test
    void assignMovieToRoom_MovieAlreadyAssigned_ShouldThrowException() {
        // Arrange
        LocalDate date = LocalDate.of(2024, 11, 24);
        LocalTime time = LocalTime.of(18, 0);

        // Create a MovieEntity with correct constructor
        Date releaseDate = new Date(); // Mock release date for the movie
        MovieEntity movie = new MovieEntity(
                "M123",           // Movie ID
                "Test Movie",     // Title
                "Director",       // Director
                releaseDate,      // Release date
                120,              // Duration in minutes
                "Genre",          // Genre
                "Rating",         // Rating
                "Description"     // Description
        );

        when(cinemaRoomRepo.findById(1L)).thenReturn(Optional.of(sampleCinemaRoomEntity));
        when(movieRepo.findById("M123")).thenReturn(Optional.of(movie));
        when(assignmentRepo.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                sampleCinemaRoomEntity, movie, date, time)).thenReturn(true);

        // Act & Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () ->
                cinemaRoomService.assignMovieToRoom("1", "M123", date, time));
        assertEquals("400 BAD_REQUEST \"Movie already assigned to this room at the specified date and time.\"", exception.getMessage());
    }

}
