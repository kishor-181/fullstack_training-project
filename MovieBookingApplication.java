package com.example.moviebooking;

import com.example.moviebooking.model.*;
import com.example.moviebooking.payment.DemoPaymentGateway;
import com.example.moviebooking.service.BookingService;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class MovieBookingApplication {
    public static void main(String[] args) {
        Movie movie = new Movie("M1", "The Example Movie", "Tamil", Duration.ofMinutes(150));

        List<Seat> seats = List.of(
                new Seat("A1", "A", 1, SeatType.REGULAR),
                new Seat("A2", "A", 2, SeatType.REGULAR),
                new Seat("B1", "B", 1, SeatType.PREMIUM),
                new Seat("B2", "B", 2, SeatType.PREMIUM)
        );
        Screen screen = new Screen("SC1", "Screen 1", seats);
        Theatre theatre = new Theatre("T1", "Example Cinemas", "Coimbatore", List.of(screen));

        Show show = new Show("SH1", movie, theatre, screen, LocalDateTime.now().plusDays(1),
                new BigDecimal("150.00"), new BigDecimal("250.00"));

        Map<String, Show> shows = new HashMap<>();
        shows.put(show.getId(), show);

        BookingService bookingService = new BookingService(shows, new DemoPaymentGateway());

        System.out.println("Movie: " + movie);
        System.out.println("Theatre: " + theatre.getName() + ", " + theatre.getCity());
        System.out.println("Available seats: " + show.getAvailableSeatIds());

        Booking booking = bookingService.book("USER-101", "SH1", List.of("A1", "B1"));
        System.out.println("Booking confirmed: " + booking);

        System.out.println("Available seats after booking: " + show.getAvailableSeatIds());

        boolean cancelled = bookingService.cancel("USER-101", booking.getId());
        System.out.println("Booking cancelled: " + cancelled);
        System.out.println("Available seats after cancellation: " + show.getAvailableSeatIds());
    }
}
