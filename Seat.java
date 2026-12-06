package com.example.moviebooking.model;

import java.util.Objects;

public class Seat {
    private final String id;
    private final String row;
    private final int number;
    private final SeatType type;

    public Seat(String id, String row, int number, SeatType type) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Seat id is required.");
        if (row == null || row.isBlank()) throw new IllegalArgumentException("Seat row is required.");
        if (number <= 0) throw new IllegalArgumentException("Seat number must be positive.");
        this.id = id;
        this.row = row;
        this.number = number;
        this.type = Objects.requireNonNull(type, "Seat type cannot be null");
    }

    public String getId() { return id; }
    public String getRow() { return row; }
    public int getNumber() { return number; }
    public SeatType getType() { return type; }

    @Override
    public String toString() { return row + number + " [" + type + "]"; }
}
