package org.jordisem3.jordisemester3.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CinemaRoomDTO {
    @NotBlank(message = "Room name cannot be empty")
    private String roomName;

    @Positive(message = "Seating capacity must be greater than 0")
    private int seatingCapacity;

    // Getters and setters...
}
