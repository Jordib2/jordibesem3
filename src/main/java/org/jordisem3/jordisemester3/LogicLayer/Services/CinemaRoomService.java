package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.repositories.CinemaRoomRepo;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaRoomService {

    @Autowired
    private CinemaRoomRepo cinemaRoomRepo;

    public List<CinemaRoom> getAllCinemaRooms() {
        return cinemaRoomRepo.getAllCinemaRooms();
    }

    public CinemaRoom addCinemaRoom(CinemaRoom cinemaRoom) {
        cinemaRoomRepo.addCinemaRoom(cinemaRoom);
        return cinemaRoom;
    }
}
