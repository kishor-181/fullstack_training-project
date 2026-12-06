package com.example.moviebooking.service;

import com.example.moviebooking.model.*;
import com.example.moviebooking.payment.PaymentGateway;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class BookingService {
    private final Map<String, Show> shows;
    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();
    private final PaymentGateway paymentGateway;

    public BookingService(Map<String, Show> shows, PaymentGateway paymentGateway) {
        this.shows = Objects.requireNonNull(shows);
        this.paymentGateway = Objects.requireNonNull(paymentGateway);
    }

    public synchronized Booking book(String userId, String showId, List<String> seatIds) {
        if (userId == null || userId.isBlank()) throw new IllegalArgumentException("User id is required.");
        Show show = shows.get(showId);
        if (show == null) throw new IllegalArgumentException("Show not found: " + showId);
        if (seatIds == null || seatIds.isEmpty()) throw new IllegalArgumentException("Select at least one seat.");

        Map<String, Seat> seatsById = new HashMap<>();
        for (Seat seat : show.getScreen().getSeats()) seatsById.put(seat.getId(), seat);

        BigDecimal total = BigDecimal.ZERO;
        for (String seatId : seatIds) {
            Seat seat = seatsById.get(seatId);
            if (seat == null) throw new IllegalArgumentException("Invalid seat: " + seatId);
            total = total.add(show.priceFor(seat));
        }

        // Reserve before payment so another booking cannot take these seats.
        if (!show.reserveSeats(seatIds)) {
            throw new IllegalStateException("One or more selected seats are no longer available.");
        }

        boolean paid;
        try {
            paid = paymentGateway.pay(userId, total);
        } catch (RuntimeException exception) {
            show.releaseSeats(seatIds);
            throw exception;
        }
        if (!paid) {
            show.releaseSeats(seatIds);
            throw new IllegalStateException("Payment failed. Seats have been released.");
        }

        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, userId, show, seatIds, total);
        bookings.put(bookingId, booking);
        return booking;
    }

    public synchronized boolean cancel(String userId, String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null || !booking.getUserId().equals(userId)
                || booking.getStatus() != BookingStatus.CONFIRMED) {
            return false;
        }
        booking.cancel();
        booking.getShow().releaseSeats(booking.getSeatIds());
        return true;
    }

    public Optional<Booking> findBooking(String bookingId) {
        return Optional.ofNullable(bookings.get(bookingId));
    }

    public List<Booking> getBookingsForUser(String userId) {
        return bookings.values().stream()
                .filter(booking -> booking.getUserId().equals(userId))
                .toList();
    }
}
