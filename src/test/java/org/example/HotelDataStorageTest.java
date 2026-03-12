package org.example;

import org.example.DataStorage.DataStorage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class HotelDataStorageTest {
    @Mock
    private DataStorage storage;

    @Test
    void testExportRoomsToFile_CalledExport() {
        Hotel hotel = new Hotel("My Hotel");
        Room room1 = new Room(1, Room.RoomCapacity.TRIPLE_ROOM, Room.RoomDesign.PRESIDENTIAL, true);
        Room room2 = new Room(2, Room.RoomCapacity.SINGLE_ROOM, Room.RoomDesign.DELUXE, true);
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        String filePath = "exportedRooms.csv";
        hotel.exportRoomsToFile(storage, filePath);
        verify(storage, times(1)).exportRooms(hotel.getRooms(), filePath);
    }
    @Test
    void testImportRoomsFromFile_UpdatedRooms() {
        String filePath = "importedRooms.csv";
        Hotel hotel = new Hotel("My Hotel");
        Room room1 = new Room(1, Room.RoomCapacity.TRIPLE_ROOM, Room.RoomDesign.PRESIDENTIAL, true);
        Room room2 = new Room(2, Room.RoomCapacity.SINGLE_ROOM, Room.RoomDesign.DELUXE, true);
        List<Room> importedRooms = Arrays.asList(room1, room2);
        when(storage.importRooms(filePath)).thenReturn(importedRooms);
        hotel.importRoomsFromFile(storage, filePath);
        assertEquals(importedRooms, hotel.getRooms());
        verify(storage, times(1)).importRooms(filePath);
    }
    @Test
    void testImportRoomsFromFile_EmptyList_DoNotUpdateRooms() {
        String filePath = "importedRooms.csv";
        when(storage.importRooms(filePath)).thenReturn(Collections.emptyList());
        Hotel hotel = new Hotel("My Hotel");
        Room room1 = new Room(1, Room.RoomCapacity.TRIPLE_ROOM, Room.RoomDesign.PRESIDENTIAL, true);
        Room room2 = new Room(2, Room.RoomCapacity.SINGLE_ROOM, Room.RoomDesign.DELUXE, true);
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        int expectedSize = hotel.getRooms().size();
        hotel.importRoomsFromFile(storage, filePath);
        assertEquals(expectedSize, hotel.getRooms().size());
        verify(storage, times(1)).importRooms(filePath);
    }
}
