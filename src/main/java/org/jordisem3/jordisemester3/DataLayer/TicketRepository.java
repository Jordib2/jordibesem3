package org.jordisem3.jordisemester3.DataLayer;

import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
    List<TicketEntity> findByUserId(Long userId);
    boolean existsByCinemaRoomMovieIdAndSeatNumber(Long cinemaRoomMovieId, String seatNumber);
}