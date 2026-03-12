package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class Reservation {
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Room room;
    private Visitor visitor;
    private double totalPrice;

    public Reservation(Reservation other) {
        if(other == null) {
            throw new IllegalArgumentException("Помилка копіювання");
        }
        this.checkInDate = other.checkInDate;
        this.checkOutDate = other.checkOutDate;
        this.room = other.room == null ? null : new Room(other.room);
        this.visitor = other.visitor == null ? null : new Visitor(other.visitor);
        this.totalPrice = other.totalPrice;
    }
    public Reservation(LocalDate checkInDate, LocalDate checkOutDate, Room room, Visitor visitor) {
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.room = room;
        this.visitor = visitor;
        totalPrice = calculateTotalPrice();
    }
    public double calculateTotalPrice() {
        if(!isValidDate()){
            throw new IllegalArgumentException("Невірні діапазон дат");
        }
        int nights = (int) ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        return room.calculateStayPrice(nights);
    }
    private boolean isValidDate() {
        return checkInDate != null && checkOutDate != null && checkInDate.isBefore(checkOutDate);
    }
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
    public Room getRoom() {
        return new Room(room);
    }
    public Visitor getVisitor() {
        return new Visitor(visitor);
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    @Override
    public String toString() {
        return "check in date: " + checkInDate + ";\ncheck out date: " + checkOutDate
                + ";\nroom --> " + room + ";\nvisitor --> " + visitor;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation reservation = (Reservation) o;
        return Objects.equals(checkInDate, reservation.checkInDate)
                && Objects.equals(checkOutDate, reservation.checkOutDate)
                && Objects.equals(room, reservation.room)
                && Objects.equals(visitor, reservation.visitor);
    }
    @Override
    public int hashCode() {
        return Objects.hash(checkInDate, checkOutDate, room, visitor);
    }
}
