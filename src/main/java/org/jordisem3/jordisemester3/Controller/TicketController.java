package org.jordisem3.jordisemester3.Controller;


import org.jordisem3.jordisemester3.Dtos.TicketDto;
import org.jordisem3.jordisemester3.Dtos.TicketRequest;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/book")
    @ResponseStatus(HttpStatus.CREATED)
    public TicketDto bookTicket(@RequestBody TicketRequest ticketRequest) {
        return ticketService.bookTicket(
                ticketRequest.getUserId(),
                ticketRequest.getCinemaRoomMovieId(),
                ticketRequest.getMovieId(),
                ticketRequest.getSeatNumber(),
                ticketRequest.getPrice()
        );
    }

    @GetMapping("/user/{userId}")
    public List<TicketDto> getUserTickets(@PathVariable String userId) {
        return ticketService.getUserTickets(userId);
    }

}
