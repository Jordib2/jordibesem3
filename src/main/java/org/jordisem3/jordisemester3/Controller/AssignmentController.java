package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.DataLayer.CinemaRoomMovieAssignmentRepository;
import org.jordisem3.jordisemester3.Dtos.AssignmentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {

    @Autowired
    private CinemaRoomMovieAssignmentRepository assignmentRepository;

    @GetMapping
    public List<AssignmentDto> getAllAssignments() {
        return assignmentRepository.findAll().stream()
                .map(entity -> new AssignmentDto(
                        entity.getId(), // Include the ID of the cinema_room_movie assignment
                        entity.getCinemaRoom().getRoomName(),
                        entity.getMovie().getTitle(),
                        entity.getAssignmentDate(),
                        entity.getBeginTime()
                ))
                .collect(Collectors.toList());
    }
}