package org.jordisem3.jordisemester3.Dtos;


public class TicketRequest {
    private String userId;
    private Long cinemaRoomMovieId;
    private String movieId;
    private String seatNumber;
    private double price;

    // Getters and Setters

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Long getCinemaRoomMovieId() {
        return cinemaRoomMovieId;
    }

    public void setCinemaRoomMovieId(Long cinemaRoomMovieId) {
        this.cinemaRoomMovieId = cinemaRoomMovieId;
    }

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}