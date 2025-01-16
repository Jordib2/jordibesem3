package org.jordisem3.jordisemester3.DataLayer.repositories;


import org.jordisem3.jordisemester3.DataLayer.CinemaRoomMovieAssignmentRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomMovieAssignmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public class CinemaRoomMovieAssignmentRepoImpl implements CinemaRoomMovieAssignmentRepo {

    private final CinemaRoomMovieAssignmentRepository jpaRepository;

    @Autowired
    public CinemaRoomMovieAssignmentRepoImpl(CinemaRoomMovieAssignmentRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
            CinemaRoomEntity cinemaRoom,
            MovieEntity movie,
            LocalDate assignmentDate,
            LocalTime beginTime) {
        return jpaRepository.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(
                cinemaRoom, movie, assignmentDate, beginTime);
    }

    @Override
    public List<CinemaRoomMovieAssignmentEntity> findByCinemaRoomAndAssignmentDate(
            CinemaRoomEntity cinemaRoom, LocalDate assignmentDate) {
        return jpaRepository.findByCinemaRoomAndAssignmentDate(cinemaRoom, assignmentDate);
    }

    @Override
    public CinemaRoomMovieAssignmentEntity save(CinemaRoomMovieAssignmentEntity assignmentEntity) {
        return jpaRepository.save(assignmentEntity);
    }
}