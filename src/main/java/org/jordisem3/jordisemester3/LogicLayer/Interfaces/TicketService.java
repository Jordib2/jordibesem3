package org.jordisem3.jordisemester3.LogicLayer.Interfaces;

import org.jordisem3.jordisemester3.Dtos.TicketDto;
import java.util.List;

public interface TicketService {
    TicketDto bookTicket(String userId, Long cinemaRoomMovieId, String movieId, String seatNumber, double price); // Updated signature
    List<TicketDto> getUserTickets(String userId);
}