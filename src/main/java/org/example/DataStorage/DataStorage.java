package org.example.DataStorage;

import org.example.Room;

import java.util.List;

public interface DataStorage {
    void exportRooms(List<Room> rooms, String filePath);
    List<Room> importRooms(String filePath);
}
