package org.jordisem3.jordisemester3.DataLayer.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "cinema_room_movie")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CinemaRoomMovieAssignmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cinema_room_id", nullable = false)
    private CinemaRoomEntity cinemaRoom;

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private MovieEntity movie;

    @Column(name = "assignment_date", nullable = false)
    private LocalDate assignmentDate;

    @Column(name = "begin_time", nullable = false)
    private LocalTime beginTime;
}
