package com.example.moviebooking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class Show {
    private final String id;
    private final Movie movie;
    private final Theatre theatre;
    private final Screen screen;
    private final LocalDateTime startTime;
    private final BigDecimal regularPrice;
    private final BigDecimal premiumPrice;
    private final Map<String, SeatStatus> seatStatuses = new HashMap<>();

    public Show(String id, Movie movie, Theatre theatre, Screen screen,
                LocalDateTime startTime, BigDecimal regularPrice, BigDecimal premiumPrice) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Show id is required.");
        this.id = id;
        this.movie = Objects.requireNonNull(movie);
        this.theatre = Objects.requireNonNull(theatre);
        this.screen = Objects.requireNonNull(screen);
        this.startTime = Objects.requireNonNull(startTime);
        this.regularPrice = positivePrice(regularPrice, "Regular price");
        this.premiumPrice = positivePrice(premiumPrice, "Premium price");
        for (Seat seat : screen.getSeats()) seatStatuses.put(seat.getId(), SeatStatus.AVAILABLE);
    }

    private static BigDecimal positivePrice(BigDecimal price, String field) {
        if (price == null || price.signum() <= 0) throw new IllegalArgumentException(field + " must be positive.");
        return price;
    }

    public String getId() { return id; }
    public Movie getMovie() { return movie; }
    public Theatre getTheatre() { return theatre; }
    public Screen getScreen() { return screen; }
    public LocalDateTime getStartTime() { return startTime; }

    public BigDecimal priceFor(Seat seat) {
        return seat.getType() == SeatType.PREMIUM ? premiumPrice : regularPrice;
    }

    public synchronized Map<String, SeatStatus> getSeatStatuses() {
        return Collections.unmodifiableMap(new HashMap<>(seatStatuses));
    }

    public synchronized List<String> getAvailableSeatIds() {
        return seatStatuses.entrySet().stream()
                .filter(entry -> entry.getValue() == SeatStatus.AVAILABLE)
                .map(Map.Entry::getKey).toList();
    }

    /** Atomically reserves all requested seats, or none of them. */
    public synchronized boolean reserveSeats(List<String> seatIds) {
        if (seatIds == null || seatIds.isEmpty()) return false;
        Set<String> uniqueIds = new HashSet<>(seatIds);
        if (uniqueIds.size() != seatIds.size()) return false;
        for (String seatId : uniqueIds) {
            if (seatStatuses.get(seatId) != SeatStatus.AVAILABLE) return false;
        }
        for (String seatId : uniqueIds) seatStatuses.put(seatId, SeatStatus.BOOKED);
        return true;
    }

    public synchronized void releaseSeats(List<String> seatIds) {
        for (String seatId : seatIds) {
            if (seatStatuses.containsKey(seatId)) seatStatuses.put(seatId, SeatStatus.AVAILABLE);
        }
    }
}
