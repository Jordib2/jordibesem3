package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.Dtos.AssignMovieRequest;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/cinema-rooms")
public class CinemaRoomController {

    @Autowired
    private CinemaRoomServiceImp cinemaRoomService;

    @GetMapping
    public List<CinemaRoom> getAllCinemaRooms() {
        return cinemaRoomService.getAllCinemaRooms();
    }

    @PostMapping
    public ResponseEntity<CinemaRoom> addCinemaRoom(@RequestBody CinemaRoom cinemaRoom) {
        CinemaRoom createdCinemaRoom = cinemaRoomService.addCinemaRoom(cinemaRoom);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCinemaRoom);
    }


    @PostMapping("/{roomId}/assign-movie")
    public ResponseEntity<String> assignMovieToRoom(@PathVariable String roomId, @RequestBody AssignMovieRequest request) {
        boolean isAssigned = cinemaRoomService.assignMovieToRoom(roomId, request.getMovieId(), request.getDate(), request.getTime());
        if (isAssigned) {
            return ResponseEntity.ok("Movie assigned successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to assign movie.");
        }
    }

}




