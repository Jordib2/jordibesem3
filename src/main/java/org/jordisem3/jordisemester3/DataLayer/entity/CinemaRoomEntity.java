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
    private Long id;

    @Column(name = "room_name", nullable = false)
    private String roomName;

    @Column(name = "seating_capacity", nullable = false)
    private int seatingCapacity;

    // Define OneToMany relationship to assignments
    @OneToMany(mappedBy = "cinemaRoom", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CinemaRoomMovieAssignmentEntity> assignments = new HashSet<>();
}
