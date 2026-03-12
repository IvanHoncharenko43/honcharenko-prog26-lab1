package org.example.DataStorage;

import org.example.Room;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FileDataStorage implements DataStorage {

    @Override
    public void exportRooms(List<Room> rooms, String filePath) {
        rooms.sort(Comparator.comparingDouble(Room::getId));
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Room room : rooms) {
                String line = room.getId() + "," + room.getCapacity() + "," +
                        room.getDesign() + "," + room.isAvailable();
                writer.write(line);
                writer.newLine();
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Room> importRooms(String filePath) {
        List<Room> rooms = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while((line = reader.readLine()) != null){
                String[] split = line.split(",");
                int id = Integer.parseInt(split[0]);
                Room.RoomCapacity capacity = Room.RoomCapacity.valueOf(split[1]);
                Room.RoomDesign design = Room.RoomDesign.valueOf(split[2]);
                boolean isAvailable = Boolean.parseBoolean(split[3]);
                rooms.add(new Room(id, capacity, design, isAvailable));
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return rooms;
    }
}
