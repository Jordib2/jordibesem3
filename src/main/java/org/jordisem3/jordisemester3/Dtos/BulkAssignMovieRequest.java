package org.jordisem3.jordisemester3.Dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class BulkAssignMovieRequest {
    private Long cinemaRoomId;
    private String movieId;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<String> daysOfWeek;
    private LocalTime time;

    // Getters and setters
}