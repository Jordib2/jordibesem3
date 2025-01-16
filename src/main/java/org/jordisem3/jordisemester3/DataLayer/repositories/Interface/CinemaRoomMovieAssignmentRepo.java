package org.jordisem3.jordisemester3.DataLayer.repositories.Interface;


import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CinemaRoomMovieAssignmentRepo {
    boolean existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
            CinemaRoomEntity cinemaRoom,
            MovieEntity movie,
            LocalDate assignmentDate,
            LocalTime beginTime);
    List<CinemaRoomMovieAssignmentEntity> findByCinemaRoomAndAssignmentDate(
            CinemaRoomEntity cinemaRoom,
            LocalDate assignmentDate);
    CinemaRoomMovieAssignmentEntity save(CinemaRoomMovieAssignmentEntity assignmentEntity);
}