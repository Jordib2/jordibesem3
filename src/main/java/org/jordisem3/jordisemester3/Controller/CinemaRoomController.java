package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cinema-rooms")
public class CinemaRoomController {

    @Autowired
    private CinemaRoomService cinemaRoomService;

    @GetMapping
    public List<CinemaRoom> getAllCinemaRooms() {
        return cinemaRoomService.getAllCinemaRooms();
    }

    @PostMapping
    public CinemaRoom addCinemaRoom(@RequestBody CinemaRoom cinemaRoom) {
        return cinemaRoomService.addCinemaRoom(cinemaRoom);
    }
}
