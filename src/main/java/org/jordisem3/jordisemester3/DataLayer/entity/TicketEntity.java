package org.jordisem3.jordisemester3.DataLayer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "cinema_room_movie_id", nullable = false)
    private Long cinemaRoomMovieId;

    @Column(name = "movie_id", nullable = false)
    private String movieId;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "purchase_time", nullable = false)
    private LocalDateTime purchaseTime;

    @Column(name = "price", nullable = false)
    private double price;
}
