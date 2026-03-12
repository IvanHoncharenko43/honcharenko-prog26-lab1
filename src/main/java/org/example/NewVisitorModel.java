package org.example;

import java.time.LocalDate;
import java.util.Objects;

public class NewVisitorModel {
    private String name;
    private Room.RoomCapacity capacity;
    private Room.RoomDesign design;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double money;
    private int previousVisits;

    public NewVisitorModel(String name, Room.RoomCapacity capacity, Room.RoomDesign design,
                           LocalDate checkInDate, LocalDate checkOutDate, double money) {
        this.name = name;
        this.capacity = capacity;
        this.design = design;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.money = money;
    }
    public NewVisitorModel(String name, Room.RoomCapacity capacity, Room.RoomDesign design,
                           LocalDate checkInDate, LocalDate checkOutDate,
                           double money, int previousVisits) {
        this.name = name;
        this.capacity = capacity;
        this.design = design;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.money = money;
        this.previousVisits = previousVisits;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Room.RoomCapacity getCapacity() {
        return capacity;
    }
    public void setCapacity(Room.RoomCapacity capacity) {
        this.capacity = capacity;
    }
    public Room.RoomDesign getDesign() {
        return design;
    }
    public void setDesign(Room.RoomDesign design) {
        this.design = design;
    }
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    public double getMoney() {
        return money;
    }
    public void setMoney(double money) {
        this.money = money;
    }
    public int getPreviousVisits() {
        return previousVisits;
    }
    public void setPreviousVisits(int previousVisits) {
        this.previousVisits = previousVisits;
    }
    @Override
    public String toString() {
        return "name = " + name + ";\ncapacity = " + capacity + ";\ndesign=" + design + ";\nmoney=" + money;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NewVisitorModel newVisitor = (NewVisitorModel) o;
        return Objects.equals(name, newVisitor.name) && capacity == newVisitor.capacity
                && design == newVisitor.design && money == newVisitor.money;
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, capacity, design, checkInDate, checkOutDate, money, previousVisits);
    }
}