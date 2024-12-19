package org.jordisem3.jordisemester3.LogicLayer;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Setter;

public class Movie {
    @Setter
    @NotBlank(message = "ID is required")
    private String id;

    @NotBlank(message = "Title is required")
    private String title;

    private String year;

    @Temporal(TemporalType.DATE)
    private Date releaseDate;

    @Positive(message = "Runtime must be positive")
    private int runtime;

    private String director;
    private String genre;
    private String imageUrl;

    // Constructor
    public Movie(String id, String title, String year, String releaseDateStr, String runtimeStr, String director, String genre, String imageUrl) {
        this.id = id;
        this.title = title;
        this.year = year;

        if (releaseDateStr != null && !releaseDateStr.isEmpty()) {
            try {
                this.releaseDate = new SimpleDateFormat("yyyy-MM-dd").parse(releaseDateStr);
            } catch (ParseException e) {
                e.printStackTrace();
                this.releaseDate = null;
            }
        } else {
            this.releaseDate = null;
        }

        // Handle runtime string parsing, default to 0 if invalid
        if (runtimeStr != null && !runtimeStr.isEmpty()) {
            try {
                this.runtime = Integer.parseInt(runtimeStr);
            } catch (NumberFormatException e) {
                this.runtime = 0;
            }
        } else {
            this.runtime = 0;
        }

        this.director = director;
        this.genre = genre;
        this.imageUrl = imageUrl; // Save the image URL
    }

    // Getters and setters...
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getId() { return this.id; }

    public String getTitle() { return this.title; }
    public String getYear() { return this.year; }
    public Date getReleaseDate() { return this.releaseDate; }
    public int getRuntime() { return this.runtime; }
    public String getDirector() { return this.director; }
    public String getGenre() { return this.genre; }

}