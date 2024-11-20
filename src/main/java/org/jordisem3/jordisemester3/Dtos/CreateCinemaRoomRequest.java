package org.jordisem3.jordisemester3.Dtos;

import lombok.Data;

@Data
public class CreateCinemaRoomRequest {
    private String roomName;
    private int seatingCapacity;
}