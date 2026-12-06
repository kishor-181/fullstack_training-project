package com.example.moviebooking.model;

import java.util.*;

public class Screen {
    private final String id;
    private final String name;
    private final List<Seat> seats;

    public Screen(String id, String name, List<Seat> seats) {
        if (id == null || id.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Screen id and name are required.");
        }
        if (seats == null || seats.isEmpty()) throw new IllegalArgumentException("A screen must have seats.");
        Set<String> ids = new HashSet<>();
        for (Seat seat : seats) {
            if (!ids.add(seat.getId())) throw new IllegalArgumentException("Duplicate seat id: " + seat.getId());
        }
        this.id = id;
        this.name = name;
        this.seats = List.copyOf(seats);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Seat> getSeats() { return seats; }
}
