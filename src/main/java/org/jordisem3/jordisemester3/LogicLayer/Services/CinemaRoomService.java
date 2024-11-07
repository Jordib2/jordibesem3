// src/main/java/org/jordisem3/jordisemester3/LogicLayer/Services/CinemaRoomService.java

package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.CinemaRoomRepository;
import org.jordisem3.jordisemester3.DataLayer.MovieRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CinemaRoomService {

    @Autowired
    private CinemaRoomRepository cinemaRoomRepository;

    @Autowired
    private MovieRepository movieRepository;

    public List<CinemaRoom> getAllCinemaRooms() {
        return cinemaRoomRepository.findAll().stream()
                .map(entity -> new CinemaRoom(entity.getRoomName(), entity.getSeatingCapacity()))
                .toList();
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
        CinemaRoomEntity savedEntity = cinemaRoomRepository.save(entity);
        return new CinemaRoom(savedEntity.getRoomName(), savedEntity.getSeatingCapacity());
    }

    public boolean assignMovieToRoom(Long roomId, Long movieId) {
        // Retrieve the cinema room
        CinemaRoomEntity room = cinemaRoomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cinema Room not found"));

        // Retrieve the movie
        MovieEntity movie = movieRepository.findById(String.valueOf(movieId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));

        // Add the movie to the cinema room
        room.getMovies().add(movie);
        cinemaRoomRepository.save(room);

        return true; // Return true if assignment was successful
    }
}
