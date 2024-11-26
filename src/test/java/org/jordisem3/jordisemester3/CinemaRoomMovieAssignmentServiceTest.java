package org.jordisem3.jordisemester3;

import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomMovieAssignmentRepo;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomMovieAssignmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;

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
}
