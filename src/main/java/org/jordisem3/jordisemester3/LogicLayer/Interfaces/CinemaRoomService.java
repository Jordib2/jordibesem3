package org.jordisem3.jordisemester3.LogicLayer.Interfaces;

import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CinemaRoomService {
    List<CinemaRoom> getAllCinemaRooms();
    CinemaRoom addCinemaRoom(CinemaRoom cinemaRoom);
    boolean assignMovieToRoom(String roomId, String movieId, LocalDate date, LocalTime time);
}
