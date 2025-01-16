package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomMovieAssignmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class CinemaRoomMovieAssignmentService {

    private final CinemaRoomMovieAssignmentRepo repository;

    @Autowired
    public CinemaRoomMovieAssignmentService(CinemaRoomMovieAssignmentRepo repository) {
        this.repository = repository;
    }

    public boolean isMovieAssignedToCinemaRoom(
            CinemaRoomEntity cinemaRoom,
            MovieEntity movie,
            LocalDate assignmentDate,
            LocalTime beginTime) {
        return repository.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                cinemaRoom, movie, assignmentDate, beginTime);
    }
    public boolean canAssignMovieToCinemaRoom(
            CinemaRoomEntity cinemaRoom,
            LocalDate assignmentDate,
            LocalTime proposedBeginTime,
            int runtime) {

        List<CinemaRoomMovieAssignmentEntity> assignments = repository.findByCinemaRoomAndAssignmentDate(
                cinemaRoom, assignmentDate);

        LocalTime proposedEndTime = proposedBeginTime.plusMinutes(runtime + 30);

        for (CinemaRoomMovieAssignmentEntity assignment : assignments) {
            LocalTime existingBeginTime = assignment.getBeginTime();
            LocalTime existingEndTime = existingBeginTime.plusMinutes(assignment.getMovie().getRuntime() + 30);

            if (proposedBeginTime.isBefore(existingEndTime) && proposedEndTime.isAfter(existingBeginTime)) {
                return false;
            }
        }
        return true;
    }
}