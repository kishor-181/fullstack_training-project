package com.example.moviebooking.model;

import java.util.*;

public class Theatre {
    private final String id;
    private final String name;
    private final String city;
    private final List<Screen> screens;

    public Theatre(String id, String name, String city, List<Screen> screens) {
        if (id == null || id.isBlank() || name == null || name.isBlank()
                || city == null || city.isBlank()) {
            throw new IllegalArgumentException("Theatre id, name and city are required.");
        }
        if (screens == null || screens.isEmpty()) throw new IllegalArgumentException("Theatre needs at least one screen.");
        this.id = id;
        this.name = name;
        this.city = city;
        this.screens = List.copyOf(screens);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public List<Screen> getScreens() { return screens; }
}
