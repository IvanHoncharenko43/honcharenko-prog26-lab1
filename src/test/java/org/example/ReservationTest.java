package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    @Test
    void testCalculateTotalPrice_Success () {
        Reservation reservation = new Reservation(
                LocalDate.of(2026, 6, 18),
                LocalDate.of(2026, 6, 27),
                new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true),
                new Visitor("Josh"));
        assertEquals(3600.0, reservation.calculateTotalPrice());
    }
    @Test
    void testCalculateTotalPrice_InvalidDate_Exception () {
        LocalDate checkInDate = LocalDate.of(2026, 6, 18);
        LocalDate checkOutDate = LocalDate.of(2026, 6, 17);
        Room room = new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true);
        Visitor visitor = new Visitor("Josh");
        assertThrows(IllegalArgumentException.class, () -> new Reservation(checkInDate, checkOutDate, room, visitor));
    }
}
