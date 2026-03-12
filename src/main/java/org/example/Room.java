package org.example;

import java.util.Objects;

public class Room {
    private int id;
    private RoomCapacity capacity;
    private RoomDesign design;
    private boolean isAvailable;

    public enum RoomCapacity {
        SINGLE_ROOM(100),
        DOUBLE_ROOM(200),
        TRIPLE_ROOM(300);

        private double pricePerNight;
        RoomCapacity(double pricePerNight) {
            this.pricePerNight = pricePerNight;
        }
        public double getPricePerNight() {
            return pricePerNight;
        }
        public void setPricePerNight(double pricePerNight) {
            this.pricePerNight = pricePerNight;
        }
    }
    public enum RoomDesign {
        STANDARD(100),
        DELUXE(200),
        PRESIDENTIAL(300);

        private double pricePerNight;
        RoomDesign(double pricePerNight) {
            this.pricePerNight = pricePerNight;
        }
        public double getPricePerNight() {
            return pricePerNight;
        }
        public void setPricePerNight(double pricePerNight) {
            this.pricePerNight = pricePerNight;
        }
    }

    public Room(Room room) {
        this.id = room.id;
        this.capacity = room.capacity;
        this.design = room.design;
        this.isAvailable = room.isAvailable;
    }
    public Room(int id, RoomCapacity capacity, RoomDesign design, boolean isAvailable) {
        this.id = id;
        this.capacity = capacity;
        this.design = design;
        this.isAvailable = isAvailable;
    }

    public double calculateStayPrice(int nights) {
        if(nights <= 0) {
            throw new IllegalArgumentException("Кількість ночей має бути більша за нуль");
        }
        return (capacity.getPricePerNight() + design.getPricePerNight()) * nights;
    }
    public int getId() {
        return id;
    }
    public RoomCapacity getCapacity() {
        return capacity;
    }
    public RoomDesign getDesign() {
        return design;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "id: " + id + ", capacity: " + capacity + ", design: " + design + ", isAvailable: " + isAvailable;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return id == room.id && design == room.design && isAvailable == room.isAvailable;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
