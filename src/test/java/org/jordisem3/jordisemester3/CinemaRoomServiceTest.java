package org.jordisem3.jordisemester3;

import org.jordisem3.jordisemester3.DataLayer.CinemaRoomRepository;
import org.jordisem3.jordisemester3.DataLayer.MovieRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CinemaRoomServiceTest {

    @Mock
    private CinemaRoomRepository cinemaRoomRepository;

    @Mock
    private MovieRepository movieRepository;

    @InjectMocks
    private CinemaRoomService cinemaRoomService;

    private CinemaRoom mockCinemaRoom;
    private CinemaRoomEntity mockCinemaRoomEntity;
    private MovieEntity mockMovieEntity;

    @BeforeEach
    public void setUp() throws Exception {
        // Initialize a valid MovieEntity with Date format
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date releaseDate = dateFormat.parse("2010-07-16"); // Convert string to Date

        mockCinemaRoom = new CinemaRoom("Room 1", 100);
        mockCinemaRoomEntity = new CinemaRoomEntity(null, "Room 1", 100, new java.util.HashSet<>());

        // Creating MovieEntity with the correct Date type for releaseDate
        mockMovieEntity = new MovieEntity("1", "Inception", "2010", releaseDate, 148, "Christopher Nolan", "Sci-Fi", "image_url");

        MockitoAnnotations.openMocks(this);
    }

    // Happy Flow for getAllCinemaRooms
    @Test
    public void testGetAllCinemaRooms_HappyFlow() {
        // Arrange: Mock the repository to return a list of cinema rooms
        when(cinemaRoomRepository.findAll()).thenReturn(java.util.List.of(mockCinemaRoomEntity));

        // Act: Call the service method
        var result = cinemaRoomService.getAllCinemaRooms();

        // Assert: Verify the result
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Room 1", result.get(0).getRoomName());
        verify(cinemaRoomRepository, times(1)).findAll();
    }

    // Should Fail for getAllCinemaRooms (if there are no cinema rooms)
    @Test
    public void testGetAllCinemaRooms_ShouldFail_NoRooms() {
        // Arrange: Mock the repository to return an empty list
        when(cinemaRoomRepository.findAll()).thenReturn(java.util.List.of());

        // Act: Call the service method
        var result = cinemaRoomService.getAllCinemaRooms();

        // Assert: Verify the result is empty
        assertTrue(result.isEmpty());
        verify(cinemaRoomRepository, times(1)).findAll();
    }

    // Happy Flow for addCinemaRoom
    @Test
    public void testAddCinemaRoom_HappyFlow() {
        // Arrange: Mock the repository to return the saved entity
        when(cinemaRoomRepository.save(any(CinemaRoomEntity.class))).thenReturn(mockCinemaRoomEntity);

        // Act: Call the service method
        CinemaRoom result = cinemaRoomService.addCinemaRoom(mockCinemaRoom);

        // Assert: Verify the result
        assertNotNull(result);
        assertEquals("Room 1", result.getRoomName());
        assertEquals(100, result.getSeatingCapacity());
        verify(cinemaRoomRepository, times(1)).save(any(CinemaRoomEntity.class));
    }

    // Should Fail for addCinemaRoom when room name is null
    @Test
    public void testAddCinemaRoom_ShouldFail_RoomNameNull() {
        // Arrange: Mock the service to throw ResponseStatusException for invalid room name
        CinemaRoom invalidCinemaRoom = new CinemaRoom(null, 100);

        // Act and Assert: Ensure an exception is thrown for null room name
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            cinemaRoomService.addCinemaRoom(invalidCinemaRoom);
        });

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());  // Using getStatusCode instead of getStatus
        assertEquals("Room name is required", exception.getReason());
    }

    // Should Fail for addCinemaRoom when seating capacity is 0 or less
    @Test
    public void testAddCinemaRoom_ShouldFail_SeatingCapacityInvalid() {
        // Arrange: Mock the service to throw ResponseStatusException for invalid seating capacity
        CinemaRoom invalidCinemaRoom = new CinemaRoom("Room 2", 0);

        // Act and Assert: Ensure an exception is thrown for invalid seating capacity
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            cinemaRoomService.addCinemaRoom(invalidCinemaRoom);
        });

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());  // Using getStatusCode instead of getStatus
        assertEquals("Seating capacity must be greater than 0", exception.getReason());
    }
    // Happy Flow for assignMovieToRoom
    @Test
    public void testAssignMovieToRoom_HappyFlow() {
        // Arrange: Mock the repository to return the cinema room and movie
        when(cinemaRoomRepository.findById(1L)).thenReturn(Optional.of(mockCinemaRoomEntity));
        when(movieRepository.findById("1")).thenReturn(Optional.of(mockMovieEntity));

        // Act: Call the service method to assign a movie to the cinema room
        boolean result = cinemaRoomService.assignMovieToRoom(1L, 1L);

        // Assert: Verify the result
        assertTrue(result);
        verify(cinemaRoomRepository, times(1)).findById(1L);
        verify(movieRepository, times(1)).findById("1");
        verify(cinemaRoomRepository, times(1)).save(mockCinemaRoomEntity);  // Ensure the room is saved after assignment
    }

    // Should Fail for assignMovieToRoom when Cinema Room is not found
    // Should Fail for assignMovieToRoom when Cinema Room is not found
    @Test
    public void testAssignMovieToRoom_ShouldFail_CinemaRoomNotFound() {
        // Arrange: Mock the repository to return an empty Optional for cinema room
        when(cinemaRoomRepository.findById(1L)).thenReturn(Optional.empty());

        // Act and Assert: Ensure an exception is thrown if cinema room is not found
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            cinemaRoomService.assignMovieToRoom(1L, 1L);
        });

        // Corrected: Use getStatusCode() instead of getStatus
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());  // Using getStatusCode instead of getStatus
        assertEquals("Cinema Room not found", exception.getReason());
    }

    // Should Fail for assignMovieToRoom when Movie is not found
    @Test
    public void testAssignMovieToRoom_ShouldFail_MovieNotFound() {
        // Arrange: Mock the repository to return the cinema room but an empty Optional for the movie
        when(cinemaRoomRepository.findById(1L)).thenReturn(Optional.of(mockCinemaRoomEntity));
        when(movieRepository.findById("1")).thenReturn(Optional.empty());

        // Act and Assert: Ensure an exception is thrown if movie is not found
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            cinemaRoomService.assignMovieToRoom(1L, 1L);
        });

        // Corrected: Use getStatusCode() instead of getStatus
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());  // Using getStatusCode instead of getStatus
        assertEquals("Movie not found", exception.getReason());
    }

}
