package org.jordisem3.jordisemester3.DataLayer.repositories;


import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.TicketRepo;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class TicketRepositoryImpl implements TicketRepo {

    private final ConcurrentHashMap<Long, TicketEntity> ticketStore = new ConcurrentHashMap<>();
    private long currentId = 1;

    @Override
    public List<TicketEntity> findByUserId(Long userId) {
        return ticketStore.values().stream()
                .filter(ticket -> ticket.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByCinemaRoomMovieIdAndSeatNumber(Long cinemaRoomMovieId, String seatNumber) {
        return ticketStore.values().stream()
                .anyMatch(ticket -> ticket.getCinemaRoomMovieId().equals(cinemaRoomMovieId)
                        && ticket.getSeatNumber().equals(seatNumber));
    }

    @Override
    public TicketEntity save(TicketEntity ticket) {
        if (ticket.getId() == null) {
            ticket.setId(currentId++);
        }
        ticketStore.put(ticket.getId(), ticket);
        return ticket;
    }
}