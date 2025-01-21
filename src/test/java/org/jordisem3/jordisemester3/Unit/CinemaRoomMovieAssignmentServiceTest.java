package org.jordisem3.jordisemester3.Unit;

import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomMovieAssignmentRepo;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomMovieAssignmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CinemaRoomMovieAssignmentServiceTest {

    private CinemaRoomMovieAssignmentRepo repositoryMock;
    private CinemaRoomMovieAssignmentService service;

    @BeforeEach
    void setUp() {
        repositoryMock = Mockito.mock(CinemaRoomMovieAssignmentRepo.class);
        service = new CinemaRoomMovieAssignmentService(repositoryMock);
    }

    @Test
    void testIsMovieAssignedToCinemaRoom_Assigned() {
        // Arrange
        CinemaRoomEntity cinemaRoom = new CinemaRoomEntity();
        MovieEntity movie = new MovieEntity();
        LocalDate date = LocalDate.of(2024, 12, 1);
        LocalTime time = LocalTime.of(14, 0);

        when(repositoryMock.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                cinemaRoom, movie, date, time)).thenReturn(true);

        // Act
        boolean result = service.isMovieAssignedToCinemaRoom(cinemaRoom, movie, date, time);

        // Assert
        assertTrue(result);
        verify(repositoryMock, times(1)).existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                cinemaRoom, movie, date, time);
    }
    @Test
    void testCanAssignMovieToCinemaRoom_Available() {
        // Arrange
        CinemaRoomEntity cinemaRoom = new CinemaRoomEntity();
        MovieEntity movie = new MovieEntity();
        LocalDate assignmentDate = LocalDate.of(2024, 12, 1);
        LocalTime proposedBeginTime = LocalTime.of(15, 0);
        int runtime = 120;

        List<CinemaRoomMovieAssignmentEntity> assignments = List.of();
        when(repositoryMock.findByCinemaRoomAndAssignmentDate(cinemaRoom, assignmentDate))
                .thenReturn(assignments);

        // Act
        boolean result = service.canAssignMovieToCinemaRoom(cinemaRoom, assignmentDate, proposedBeginTime, runtime);

        // Assert
        assertTrue(result);
        verify(repositoryMock, times(1)).findByCinemaRoomAndAssignmentDate(cinemaRoom, assignmentDate);
    }
    @Test
    void testCanAssignMovieToCinemaRoom_NotAvailable() {
        // Arrange
        CinemaRoomEntity cinemaRoom = new CinemaRoomEntity();
        MovieEntity movie = new MovieEntity();
        movie.setRuntime(120); // Set the runtime for the movie

        LocalDate assignmentDate = LocalDate.of(2024, 12, 1);
        LocalTime proposedBeginTime = LocalTime.of(15, 0); // Proposed start time
        int proposedRuntime = 120; // Proposed movie runtime: 2 hours
        LocalTime proposedEndTime = proposedBeginTime.plusMinutes(proposedRuntime + 30); // End time includes the 30-minute buffer

        // Existing assignment that overlaps with proposed time
        CinemaRoomMovieAssignmentEntity existingAssignment = new CinemaRoomMovieAssignmentEntity();
        existingAssignment.setBeginTime(LocalTime.of(14, 30)); // Existing movie starts at 14:30
        existingAssignment.setMovie(movie); // Set the same movie
        existingAssignment.setAssignmentDate(assignmentDate);

        // Existing movie also has a runtime of 120 minutes, plus 30 minutes for padding (end time 16:30)
        LocalTime existingEndTime = existingAssignment.getBeginTime().plusMinutes(movie.getRuntime() + 30);

        List<CinemaRoomMovieAssignmentEntity> assignments = List.of(existingAssignment);

        // Mock repository call to simulate that there is already an assignment at that time
        when(repositoryMock.findByCinemaRoomAndAssignmentDate(cinemaRoom, assignmentDate))
                .thenReturn(assignments);

        // Act
        boolean result = service.canAssignMovieToCinemaRoom(cinemaRoom, assignmentDate, proposedBeginTime, proposedRuntime);

        // Assert
        // The existing movie overlaps with the proposed movie time, so it should return false
        assertFalse(result, "The proposed movie should overlap with the existing assignment.");
        verify(repositoryMock, times(1)).findByCinemaRoomAndAssignmentDate(cinemaRoom, assignmentDate);
    }




}
