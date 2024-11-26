package org.jordisem3.jordisemester3.DataLayer.repositories.Interface;

import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;

import java.util.List;

public interface TicketRepo {
    List<TicketEntity> findByUserId(Long userId);
    boolean existsByCinemaRoomMovieIdAndSeatNumber(Long cinemaRoomMovieId, String seatNumber);
    TicketEntity save(TicketEntity ticket);
}