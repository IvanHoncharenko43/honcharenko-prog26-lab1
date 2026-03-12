package org.example;

import java.util.Objects;

public class Visitor {
    private String name;
    private int previousVisits;

    public Visitor(Visitor other) {
        this.name = other.name;
        this.previousVisits = other.previousVisits;
    }
    public Visitor(String name) {
        this.name = name;
    }
    public Visitor(String name, int previousVisits) {
        this.name = name;
        this.previousVisits = previousVisits;
    }
    public boolean isVIP() {
        return previousVisits >= 10;
    }
    public void addVisit() {
        previousVisits++;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getPreviousVisits() {
        return previousVisits;
    }
    @Override
    public String toString() {
        return "name: " + name + ", previousVisits: " + previousVisits;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return Objects.equals(name, visitor.name) && previousVisits == visitor.previousVisits;
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, previousVisits);
    }
}