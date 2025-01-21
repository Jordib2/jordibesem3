package org.jordisem3.jordisemester3.Unit;

import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CinemaRoomTest {

    @Test
    void testDefaultConstructor() {
        // Arrange & Act
        CinemaRoom cinemaRoom = new CinemaRoom();

        // Assert
        assertNull(cinemaRoom.getId(), "Default ID should be null");
        assertNull(cinemaRoom.getRoomName(), "Default roomName should be null");
        assertEquals(0, cinemaRoom.getSeatingCapacity(), "Default seatingCapacity should be 0");
    }

    @Test
    void testParameterizedConstructor() {
        // Arrange & Act
        CinemaRoom cinemaRoom = new CinemaRoom(1L, "Room A", 100);

        // Assert
        assertEquals(1L, cinemaRoom.getId(), "ID should be 1L");
        assertEquals("Room A", cinemaRoom.getRoomName(), "Room name should be 'Room A'");
        assertEquals(100, cinemaRoom.getSeatingCapacity(), "Seating capacity should be 100");
    }

    @Test
    void testSettersAndGetters() {
        // Arrange
        CinemaRoom cinemaRoom = new CinemaRoom();

        // Act
        cinemaRoom.setId(2L);
        cinemaRoom.setRoomName("Room B");
        cinemaRoom.setSeatingCapacity(200);

        // Assert
        assertEquals(2L, cinemaRoom.getId(), "ID should be 2L");
        assertEquals("Room B", cinemaRoom.getRoomName(), "Room name should be 'Room B'");
        assertEquals(200, cinemaRoom.getSeatingCapacity(), "Seating capacity should be 200");
    }

    @Test
    void testUpdateValues() {
        // Arrange
        CinemaRoom cinemaRoom = new CinemaRoom(1L, "Room A", 100);

        // Act
        cinemaRoom.setRoomName("Room C");
        cinemaRoom.setSeatingCapacity(150);

        // Assert
        assertEquals("Room C", cinemaRoom.getRoomName(), "Room name should be updated to 'Room C'");
        assertEquals(150, cinemaRoom.getSeatingCapacity(), "Seating capacity should be updated to 150");
    }

    @Test
    void testEquality() {
        // Arrange
        CinemaRoom cinemaRoom1 = new CinemaRoom(1L, "Room A", 100);
        CinemaRoom cinemaRoom2 = new CinemaRoom(1L, "Room A", 100);

        // Assert
        assertEquals(cinemaRoom1.getId(), cinemaRoom2.getId(), "Both rooms should have the same ID");
        assertEquals(cinemaRoom1.getRoomName(), cinemaRoom2.getRoomName(), "Both rooms should have the same name");
        assertEquals(cinemaRoom1.getSeatingCapacity(), cinemaRoom2.getSeatingCapacity(), "Both rooms should have the same seating capacity");
    }

    @Test
    void testInequality() {
        // Arrange
        CinemaRoom cinemaRoom1 = new CinemaRoom(1L, "Room A", 100);
        CinemaRoom cinemaRoom2 = new CinemaRoom(2L, "Room B", 200);

        // Assert
        assertNotEquals(cinemaRoom1.getId(), cinemaRoom2.getId(), "Rooms should have different IDs");
        assertNotEquals(cinemaRoom1.getRoomName(), cinemaRoom2.getRoomName(), "Rooms should have different names");
        assertNotEquals(cinemaRoom1.getSeatingCapacity(), cinemaRoom2.getSeatingCapacity(), "Rooms should have different seating capacities");
    }
}
