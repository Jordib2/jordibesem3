package org.jordisem3.jordisemester3.LogicLayer;

public class CinemaRoom {
    private Long id; // Add this field
    private String roomName;
    private int seatingCapacity;

    public CinemaRoom() {
    }

    public CinemaRoom(Long id, String roomName, int seatingCapacity) {
        this.id = id;
        this.roomName = roomName;
        this.seatingCapacity = seatingCapacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }
}