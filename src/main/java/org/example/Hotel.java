package org.example;

import org.example.DataStorage.DataStorage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Hotel {
    private String name;
    private List<Room> rooms;
    private List<Reservation> reservations;

    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }
    public Hotel(String name, List<Room> rooms) {
        this.name = name;
        this.rooms = new ArrayList<>(rooms);
        this.reservations = new ArrayList<>();
    }
    public Hotel(String name, List<Room> rooms, List<Reservation> reservations) {
        this.name = name;
        this.rooms = new ArrayList<>(rooms);
        this.reservations = new ArrayList<>(reservations);
    }

    public void addRoom(Room room) {
        if(room == null || existsRoomById(room.getId())) {
            throw new IllegalArgumentException("Невірний формат кімнати або вона вже існує");
        }
        this.rooms.add(new Room(room));
    }
    private boolean existsRoomById(int id) {
        for(Room room : rooms) {
            if(room.getId() == id) {
                return true;
            }
        }
        return false;
    }
    public void removeRoomById(int roomId) {
        if(roomId <= 0) {
            throw new IllegalArgumentException("Невірний формат id для кімнати");
        }
        for (Room room : rooms) {
            if(room.getId() == roomId) {
                rooms.remove(room);
                return;
            }
        }
        throw new IllegalArgumentException("Такої кімнати не існує");
    }
    public Reservation registerVisitor(NewVisitorModel newVisitorModel, int nights) {
        if(!isValidRegisterInput(newVisitorModel, nights)) {
            throw new IllegalArgumentException("Невірні вхідні дані");
        }
        String newVisitorName = newVisitorModel.getName();
        Room.RoomCapacity roomCapacity = newVisitorModel.getCapacity();
        Room.RoomDesign roomDesign = newVisitorModel.getDesign();
        Room room = findAvailableRoom(roomCapacity, roomDesign);
        if(room == null) {
            throw new IllegalArgumentException("Немає вільної кімнати із заданими характеристиками");
        }
        double calculatedStayPrice = room.calculateStayPrice(nights);
        if (newVisitorModel.getMoney() < calculatedStayPrice) {
            throw new IllegalArgumentException("Недостаньо коштів, має бути: " + calculatedStayPrice);
        }
        room.setAvailable(false);
        Reservation reservation = createReservation(newVisitorName, room,
                newVisitorModel.getCheckInDate(), newVisitorModel.getCheckOutDate(),
                newVisitorModel.getPreviousVisits());
        reservations.add(reservation);
        return new Reservation(reservation);
    }
    private boolean isValidRegisterInput(NewVisitorModel newVisitorModel, int nights) {
        return newVisitorModel != null && nights > 0 &&
                newVisitorModel.getName() != null && newVisitorModel.getCapacity() != null &&
                newVisitorModel.getDesign() != null;
    }
    public Room findAvailableRoom(Room.RoomCapacity capacity, Room.RoomDesign design) {
        for(Room room : rooms) {
            if (room.getCapacity() == capacity && room.getDesign() == design && room.isAvailable()) {
                return room;
            }
        }
        return null;
    }
    private Reservation createReservation(String name, Room room, LocalDate checkInDate, LocalDate checkOutDate, int previousVisits) {
        Visitor visitor = new Visitor(name, previousVisits);
        Reservation reservation = new Reservation(checkInDate, checkOutDate, room, visitor);
        return reservation;
    }
    public void exportRoomsToFile(DataStorage storage, String filePath) {
        storage.exportRooms(rooms, filePath);
    }
    public void importRoomsFromFile(DataStorage storage, String filePath) {
        List<Room> importedRooms = storage.importRooms(filePath);
        if(importedRooms != null && !importedRooms.isEmpty()) {
            this.rooms = new ArrayList<>(importedRooms);
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }
    public void setRooms(List<Room> rooms) {
        this.rooms = new ArrayList<>(rooms);
    }
    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }
    public void setReservations(List<Reservation> reservations) {
        this.reservations = new ArrayList<>(reservations);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Hotel hotel = (Hotel) o;
        return Objects.equals(name, hotel.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}