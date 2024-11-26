// src/main/java/org/jordisem3/jordisemester3/LogicLayer/Services/CinemaRoomService.java

package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.CinemaRoomMovieAssignmentRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomRepo;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.MovieRepo;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.CinemaRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CinemaRoomServiceImp implements CinemaRoomService {

    @Autowired
    private CinemaRoomRepo cinemaRoomRepo ;

    @Autowired
    private MovieRepo movieRepo;

    private final CinemaRoomMovieAssignmentRepository cinemaRoomMovieAssignmentRepo;

    public List<CinemaRoom> getAllCinemaRooms() {
        return cinemaRoomRepo.findAll().stream()
                .map(entity -> new CinemaRoom(entity.getId(), entity.getRoomName(), entity.getSeatingCapacity()))
                .collect(Collectors.toList());
    }

    public CinemaRoom addCinemaRoom(CinemaRoom cinemaRoom) {
        if (cinemaRoom.getRoomName() == null || cinemaRoom.getRoomName().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Room name is required");
        }
        if (cinemaRoom.getSeatingCapacity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Seating capacity must be greater than 0");
        }

        CinemaRoomEntity entity = CinemaRoomEntity.builder()
                .roomName(cinemaRoom.getRoomName())
                .seatingCapacity(cinemaRoom.getSeatingCapacity())
                .build();
        CinemaRoomEntity savedEntity = cinemaRoomRepo.save(entity);

        // Include the ID in the new CinemaRoom instance
        return new CinemaRoom(savedEntity.getId(), savedEntity.getRoomName(), savedEntity.getSeatingCapacity());
    }


    public CinemaRoomServiceImp(CinemaRoomRepo cinemaRoomRepo, MovieRepo movieRepo, CinemaRoomMovieAssignmentRepository cinemaRoomMovieAssignmentRepo) {
        this.cinemaRoomRepo = cinemaRoomRepo;
        this.movieRepo = movieRepo;
        this.cinemaRoomMovieAssignmentRepo = cinemaRoomMovieAssignmentRepo;
    }

    public boolean assignMovieToRoom(String roomId, String movieId, LocalDate date, LocalTime time) {
        // Retrieve the cinema room
        CinemaRoomEntity room = cinemaRoomRepo.findById(Long.valueOf(roomId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cinema Room not found"));

        // Retrieve the movie
        MovieEntity movie = movieRepo.findById(movieId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));

        // Check if this assignment already exists for the same date and time
        boolean assignmentExists = cinemaRoomMovieAssignmentRepo.existsByCinemaRoomAndMovieAndAssignmentDateAndBeginTime(room, movie, date, time);

        if (assignmentExists) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Movie already assigned to this room at the specified date and time.");
        }

        // Create a new assignment and set details
        CinemaRoomMovieAssignmentEntity assignment = CinemaRoomMovieAssignmentEntity.builder()
                .cinemaRoom(room)
                .movie(movie)
                .assignmentDate(date)
                .beginTime(time)
                .build();

        // Save the assignment to the database
        cinemaRoomMovieAssignmentRepo.save(assignment);

        return true; // Return true if assignment was successful
    }


}