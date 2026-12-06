package com.example.moviebooking.model;

import java.time.Duration;
import java.util.Objects;

public class Movie {
    private final String id;
    private final String title;
    private final String language;
    private final Duration duration;

    public Movie(String id, String title, String language, Duration duration) {
        this.id = requireText(id, "Movie id");
        this.title = requireText(title, "Movie title");
        this.language = requireText(language, "Language");
        this.duration = Objects.requireNonNull(duration, "Duration cannot be null");
        if (duration.isZero() || duration.isNegative()) {
            throw new IllegalArgumentException("Duration must be positive.");
        }
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " is required.");
        return value;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public Duration getDuration() { return duration; }

    @Override
    public String toString() {
        return title + " (" + language + ", " + duration.toMinutes() + " mins)";
    }
}
