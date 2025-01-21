package org.jordisem3.jordisemester3.Intergration;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomRepo;
import org.jordisem3.jordisemester3.LogicLayer.CinemaRoom;
import org.jordisem3.jordisemester3.LogicLayer.Services.CinemaRoomServiceImp;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest // This annotation loads the full Spring Boot context
@Transactional // Ensures that database changes are rolled back after the test
class CinemaRoomServiceIntegrationTest {

    @Autowired
    private CinemaRoomServiceImp cinemaRoomService;

    @Autowired
    private CinemaRoomRepo cinemaRoomRepo;

    @Test
    void testGetAllCinemaRooms_ShouldReturnRoomsFromDatabase() {
        // Arrange: Save a new cinema room in the test database
        CinemaRoomEntity room = new CinemaRoomEntity();
        room.setRoomName("Room 1");
        room.setSeatingCapacity(100);
        cinemaRoomRepo.save(room);

        // Act: Retrieve all cinema rooms from the service
        List<CinemaRoom> rooms = cinemaRoomService.getAllCinemaRooms();

        // Assert: The room we saved should be present in the list of rooms
        assertNotNull(rooms, "Rooms list should not be null");
        assertEquals(5, rooms.size(), "There should be one room");
        assertEquals("Main Hall", rooms.get(0).getRoomName(), "Room name should match 'Main Hall'");
    }

    @Test
    void testAddCinemaRoom_ShouldSaveAndReturnRoom() {
        // Arrange: Create a new cinema room object
        CinemaRoom newRoom = new CinemaRoom(null, "Room 2", 150);

        // Act: Save the new room via the service
        CinemaRoom savedRoom = cinemaRoomService.addCinemaRoom(newRoom);

        // Assert: The room should be saved successfully with the correct name and seating capacity
        assertNotNull(savedRoom, "Saved room should not be null");
        assertEquals("Room 2", savedRoom.getRoomName(), "Room name should be 'Room 2'");
        assertEquals(150, savedRoom.getSeatingCapacity(), "Seating capacity should be 150");
    }
}
