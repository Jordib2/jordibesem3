package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.CinemaRoomMovieAssignmentRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class CinemaRoomMovieAssignmentService {

    private final CinemaRoomMovieAssignmentRepository repository;

    @Autowired
    public CinemaRoomMovieAssignmentService(CinemaRoomMovieAssignmentRepository repository) {
        this.repository = repository;
    }

    /**
     * Check if a movie is already assigned to a cinema room on a given date and time.
     *
     * @param cinemaRoom The cinema room entity.
     * @param movie The movie entity.
     * @param assignmentDate The assignment date.
     * @param beginTime The start time for the movie.
     * @return true if the movie is already assigned, false otherwise.
     */
    public boolean isMovieAssignedToCinemaRoom(
            CinemaRoomEntity cinemaRoom,
            MovieEntity movie,
            LocalDate assignmentDate,
            LocalTime beginTime) {
        return repository.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                cinemaRoom, movie, assignmentDate, beginTime);
    }
}