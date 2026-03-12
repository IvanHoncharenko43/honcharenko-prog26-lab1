package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {

    @Test
    void testCalculateStayPrice_Success() {
        Room room = new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true);
        assertEquals(2800.0, room.calculateStayPrice(7));
    }
    @Test
    void testCalculateStayPrice_InvalidInput_Exception() {
        Room room = new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true);
        assertThrows(IllegalArgumentException.class, () -> room.calculateStayPrice(-1));
    }
}
