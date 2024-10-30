package org.jordisem3.jordisemester3.LogicLayer;

public class CinemaRoom {
    private String roomName;
    private int seatingCapacity;

    public CinemaRoom() {
    }

    public CinemaRoom(String roomName, int seatingCapacity) {
        this.roomName = roomName;
        this.seatingCapacity = seatingCapacity;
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
