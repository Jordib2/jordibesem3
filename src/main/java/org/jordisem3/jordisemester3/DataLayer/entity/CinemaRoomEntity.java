// src/main/java/org/jordisem3/jordisemester3/DataLayer/entity/CinemaRoomEntity.java

package org.jordisem3.jordisemester3.DataLayer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cinema_room")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CinemaRoomEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary Key

    @Column(name = "room_name", nullable = false)
    private String roomName;

    @Column(name = "seating_capacity", nullable = false)
    private int seatingCapacity;

    @ManyToMany // This is the relationship with MovieEntity
    @JoinTable(
            name = "cinema_room_movie",
            joinColumns = @JoinColumn(name = "cinema_room_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_id")
    )
    private Set<MovieEntity> movies = new HashSet<>(); // Initialize the Set to avoid NullPointerExceptions
}
