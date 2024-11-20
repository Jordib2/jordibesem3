package org.jordisem3.jordisemester3.Dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AssignMovieRequest {
    private Long cinemaRoomId; // This matches the ID type in CinemaRoomEntity
    private String movieId;    // This matches the ID type in MovieEntity
    private LocalDate date;
    private LocalTime time;

    // Getters and setters
    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }
}
