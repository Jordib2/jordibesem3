package org.jordisem3.jordisemester3.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TicketDto {
    private Long id;
    private Long userId;
    private Long cinemaRoomMovieId;
    private String movieId; // New field
    private String seatNumber;
    private LocalDateTime purchaseTime;
    private double price;
}