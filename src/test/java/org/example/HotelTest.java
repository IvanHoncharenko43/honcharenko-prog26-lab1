package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class HotelTest {
    private Hotel hotel;
    private Room doubleDeluxeRoom;

    @BeforeEach
    void setUp () {
        hotel = new Hotel("My Hotel");
        doubleDeluxeRoom = new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true);
        hotel.addRoom(doubleDeluxeRoom);
    }

    @Test
    void testAddRoom () {
        Room room = new Room(501, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true);
        hotel.addRoom(room);
        assertNotNull(hotel.findAvailableRoom(Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE));
    }
    @Test
    void testAddDuplicatedRoom_Exception () {
        Room duplicatedRoom = new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true);
        assertThrows(IllegalArgumentException.class, () -> hotel.addRoom(duplicatedRoom));
    }
    @Test
    void testAddNullRoom_Exception () {
        Room room1 = null;
        assertThrows(IllegalArgumentException.class, () -> hotel.addRoom(room1));
    }
    @Test
    void testRemoveRoomById () {
        int roomIdToRemove = 1;
        hotel.removeRoomById(1);
        boolean exists = false;
        for(Room rooms : hotel.getRooms()) {
            if(rooms.getId() == roomIdToRemove) {
                exists = true;
                break;
            }
        }
        assertFalse(exists);
    }
    @Test
    void testRemoveRoomByNonExistingId_Exception () {
        int roomIdToRemove = 1000;
        assertThrows(IllegalArgumentException.class, () -> hotel.removeRoomById(roomIdToRemove));
    }
    @Test
    void testRemoveInvalidIdRoom_Exception () {
        assertThrows(IllegalArgumentException.class, () -> hotel.removeRoomById(-1));
    }
    @Test
    void testFindAvailableRoom_Success () {
        Room room = hotel.findAvailableRoom(Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE);
        assertEquals(doubleDeluxeRoom, room);
    }
    @Test
    void testFindAvailableRoom_NotFound_Null () {
        assertNull(hotel.findAvailableRoom(Room.RoomCapacity.SINGLE_ROOM, Room.RoomDesign.DELUXE));
    }
    @Test
    void testRegisterVisitor() {
        NewVisitorModel newVisitorModel = new NewVisitorModel("Josh",
                Room.RoomCapacity.DOUBLE_ROOM,
                Room.RoomDesign.DELUXE,
                LocalDate.of(2026, 6, 18),
                LocalDate.of(2026, 6, 27), 3600.0);
        Reservation actualReservation = hotel.registerVisitor(newVisitorModel, 7);
        doubleDeluxeRoom.setAvailable(false);
        Reservation expectedReservation = new Reservation(
                LocalDate.of(2026, 6, 18),
                LocalDate.of(2026, 6, 27),
                doubleDeluxeRoom, new Visitor("Josh"));
        assertEquals(expectedReservation, actualReservation);
    }
    @Test
    void testRegisterVisitorByInvalidData_Exception () {
        NewVisitorModel newVisitorModel = null;
        assertThrows(IllegalArgumentException.class, () -> hotel.registerVisitor(newVisitorModel, 7));
    }
    @Test
    void testRegisterVisitor_NotEnoughMoney_Exception () {
        NewVisitorModel newVisitorModel = new NewVisitorModel("Josh",
                Room.RoomCapacity.DOUBLE_ROOM,
                Room.RoomDesign.DELUXE,
                LocalDate.of(2026, 6, 18),
                LocalDate.of(2026, 6, 27), 500);
        assertThrows(IllegalArgumentException.class, () -> hotel.registerVisitor(newVisitorModel, 7));
    }
    @Test
    void testRegisterVisitor_RoomNotFound_Exception () {
        NewVisitorModel newVisitorModel = new NewVisitorModel("Josh",
                Room.RoomCapacity.DOUBLE_ROOM,
                Room.RoomDesign.PRESIDENTIAL,
                LocalDate.of(2026, 6, 18),
                LocalDate.of(2026, 6, 27), 500);
        assertThrows(IllegalArgumentException.class, () -> hotel.registerVisitor(newVisitorModel, 7));
    }
}
