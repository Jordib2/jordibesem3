package org.jordisem3.jordisemester3.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AssignmentDto {
    private Long id; // Add this field
    private String cinemaRoomName;
    private String movieTitle;
    private LocalDate assignmentDate;
    private LocalTime beginTime;

    public AssignmentDto(Long id, String cinemaRoomName, String movieTitle, LocalDate assignmentDate, LocalTime beginTime) {
        this.id = id; // Set the ID
        this.cinemaRoomName = cinemaRoomName;
        this.movieTitle = movieTitle;
        this.assignmentDate = assignmentDate;
        this.beginTime = beginTime;
    }
}