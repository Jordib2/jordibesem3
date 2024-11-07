package org.jordisem3.jordisemester3.DataLayer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "movie")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieEntity {
    @Id
    private String id; // Primary Key

    @Column(nullable = false)
    private String title;

    private String year;

    @Column(name = "release_date")
    @Temporal(TemporalType.DATE)
    private Date releaseDate;

    private int runtime;

    private String director;

    private String genre;

    private String imageUrl; // For storing image URLs
    //push change
}
