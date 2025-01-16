package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.DataLayer.CinemaRoomMovieAssignmentRepository;
import org.jordisem3.jordisemester3.DataLayer.CinemaRoomRepository;
import org.jordisem3.jordisemester3.DataLayer.MovieRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomMovieAssignmentEntity;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.Dtos.AssignMovieRequest;
import org.jordisem3.jordisemester3.Dtos.BulkAssignMovieRequest;
import org.jordisem3.jordisemester3.Dtos.CreateCinemaRoomRequest;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomMovieAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/cinema-room-movie-assignments")
public class CinemaRoomMovieAssignmentController {

    @Autowired
    private CinemaRoomRepository cinemaRoomRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private CinemaRoomMovieAssignmentRepository cinemaRoomMovieAssignmentRepository;

    private final CinemaRoomMovieAssignmentService service;

    @Autowired
    public CinemaRoomMovieAssignmentController(CinemaRoomMovieAssignmentService service) {
        this.service = service;
    }

    /**
     * Endpoint to check if a movie is assigned to a cinema room at a specific date and time.
     *
     * @param cinemaRoomId The ID of the cinema room.
     * @param movieId      The ID of the movie.
     * @param assignmentDate The date of the assignment.
     * @param beginTime    The start time of the movie.
     * @return A response indicating whether the movie is assigned or not.
     */

    @GetMapping("/check-assignment")
    public boolean checkAssignment(
            @RequestParam Long cinemaRoomId,
            @RequestParam String movieId,
            @RequestParam LocalDate assignmentDate,
            @RequestParam LocalTime beginTime) {

        // Fetch the cinema room and movie entities from the database
        CinemaRoomEntity cinemaRoom = cinemaRoomRepository.findById(cinemaRoomId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid cinema room ID"));

        MovieEntity movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid movie ID"));

        // Call the service to check if the movie is assigned to the cinema room
        return service.isMovieAssignedToCinemaRoom(cinemaRoom, movie, assignmentDate, beginTime);
    }

    /**
     * Endpoint to assign a movie to a cinema room.
     *
     * @param request The request body containing the assignment details.
     * @return A response indicating the success or failure of the operation.
     */
    @PostMapping("/assign")
    public ResponseEntity<String> assignMovie(@RequestBody AssignMovieRequest request) {
        // Validate and fetch cinema room
        CinemaRoomEntity cinemaRoom = cinemaRoomRepository.findById(request.getCinemaRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid cinema room ID"));

        // Validate and fetch movie
        MovieEntity movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid movie ID"));

        // Check if the room is available
        boolean canAssign = service.canAssignMovieToCinemaRoom(
                cinemaRoom,
                request.getDate(),
                request.getTime(),
                movie.getRuntime());

        if (!canAssign) {
            return ResponseEntity.badRequest()
                    .body("Cannot assign movie to this room at the given time. Room is not available.");
        }

        // Create a new assignment entity
        CinemaRoomMovieAssignmentEntity assignment = CinemaRoomMovieAssignmentEntity.builder()
                .cinemaRoom(cinemaRoom)
                .movie(movie)
                .assignmentDate(request.getDate())
                .beginTime(request.getTime())
                .build();

        // Save the assignment
        cinemaRoomMovieAssignmentRepository.save(assignment);

        return ResponseEntity.ok("Movie assigned successfully.");
    }
    @PostMapping("/create-cinema-room")
    public ResponseEntity<String> createCinemaRoom(@RequestBody CreateCinemaRoomRequest request) {
        // Create and save a new CinemaRoomEntity
        CinemaRoomEntity cinemaRoom = CinemaRoomEntity.builder()
                .roomName(request.getRoomName())
                .seatingCapacity(request.getSeatingCapacity())
                .build();

        CinemaRoomEntity savedCinemaRoom = cinemaRoomRepository.save(cinemaRoom);

        return ResponseEntity.ok("Cinema room created with ID: " + savedCinemaRoom.getId());
    }
    /**
     * Endpoint to delete an assignment by ID.
     * @param id The ID of the assignment to delete.
     * @return ResponseEntity indicating success or failure.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAssignment(@PathVariable Long id) {
        try {
            if (cinemaRoomMovieAssignmentRepository.existsById(id)) {
                cinemaRoomMovieAssignmentRepository.deleteById(id);
                return ResponseEntity.ok("Assignment deleted successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Assignment not found.");
            }
        } catch (Exception e) {
            // Log the error for debugging
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting assignment: " + e.getMessage());
        }
    }
    @PostMapping("/bulk-assign")
    public ResponseEntity<String> bulkAssignMovie(@RequestBody BulkAssignMovieRequest request) {
        CinemaRoomEntity cinemaRoom = cinemaRoomRepository.findById(request.getCinemaRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid cinema room ID"));

        MovieEntity movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid movie ID"));

        LocalDate currentDate = request.getStartDate();
        while (!currentDate.isAfter(request.getEndDate())) {
            if (request.getDaysOfWeek().contains(currentDate.getDayOfWeek().name())) {
                boolean canAssign = service.canAssignMovieToCinemaRoom(
                        cinemaRoom, currentDate, request.getTime(), movie.getRuntime());

                if (canAssign) {
                    CinemaRoomMovieAssignmentEntity assignment = CinemaRoomMovieAssignmentEntity.builder()
                            .cinemaRoom(cinemaRoom)
                            .movie(movie)
                            .assignmentDate(currentDate)
                            .beginTime(request.getTime())
                            .build();

                    cinemaRoomMovieAssignmentRepository.save(assignment);
                }
            }
            currentDate = currentDate.plusDays(1);
        }

        return ResponseEntity.ok("Bulk assignment completed.");
    }

}