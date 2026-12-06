package com.example.moviebooking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Booking {
    private final String id;
    private final String userId;
    private final Show show;
    private final List<String> seatIds;
    private final BigDecimal totalAmount;
    private final LocalDateTime bookedAt;
    private BookingStatus status;

    public Booking(String id, String userId, Show show, List<String> seatIds, BigDecimal totalAmount) {
        this.id = id;
        this.userId = userId;
        this.show = show;
        this.seatIds = List.copyOf(seatIds);
        this.totalAmount = totalAmount;
        this.bookedAt = LocalDateTime.now();
        this.status = BookingStatus.CONFIRMED;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public Show getShow() { return show; }
    public List<String> getSeatIds() { return seatIds; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public LocalDateTime getBookedAt() { return bookedAt; }
    public BookingStatus getStatus() { return status; }
    public void cancel() { status = BookingStatus.CANCELLED; }

    @Override
    public String toString() {
        return "Booking{id='" + id + "', movie='" + show.getMovie().getTitle()
                + "', seats=" + seatIds + ", amount=" + totalAmount + ", status=" + status + "}";
    }
}
