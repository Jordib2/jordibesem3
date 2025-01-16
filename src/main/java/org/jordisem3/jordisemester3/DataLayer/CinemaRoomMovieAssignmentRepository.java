package org.jordisem3.jordisemester3.DataLayer;

import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface CinemaRoomMovieAssignmentRepository extends JpaRepository<CinemaRoomMovieAssignmentEntity, Long> {

    // Custom method to check if a movie is already assigned to the cinema room at the specified date and time
    boolean existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
            CinemaRoomEntity cinemaRoom,
            MovieEntity movie,
            LocalDate assignmentDate,
            LocalTime beginTime);
    List<CinemaRoomMovieAssignmentEntity> findByCinemaRoomAndAssignmentDate(
            CinemaRoomEntity cinemaRoom,
            LocalDate assignmentDate);
}