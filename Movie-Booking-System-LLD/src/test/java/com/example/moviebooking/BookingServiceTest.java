package com.example.moviebooking;

import com.example.moviebooking.model.*;
import com.example.moviebooking.payment.PaymentGateway;
import com.example.moviebooking.service.BookingService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {
    private record Fixture(Show show, BookingService service) {}

    private Fixture fixture(PaymentGateway gateway) {
        Movie movie = new Movie("M1", "Test Movie", "Tamil", Duration.ofMinutes(120));
        List<Seat> seats = List.of(
                new Seat("A1", "A", 1, SeatType.REGULAR),
                new Seat("B1", "B", 1, SeatType.PREMIUM)
        );
        Screen screen = new Screen("SC1", "Screen 1", seats);
        Theatre theatre = new Theatre("T1", "Test Theatre", "Chennai", List.of(screen));
        Show show = new Show("SH1", movie, theatre, screen, LocalDateTime.now().plusDays(1),
                new BigDecimal("100"), new BigDecimal("200"));
        Map<String, Show> shows = new HashMap<>();
        shows.put(show.getId(), show);
        return new Fixture(show, new BookingService(shows, gateway));
    }

    @Test
    void booksSeatsAndCalculatesPrice() {
        Fixture f = fixture((user, amount) -> true);
        Booking booking = f.service.book("U1", "SH1", List.of("A1", "B1"));
        assertEquals(new BigDecimal("300"), booking.getTotalAmount());
        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
        assertFalse(f.show.getAvailableSeatIds().contains("A1"));
    }

    @Test
    void preventsDoubleBooking() {
        Fixture f = fixture((user, amount) -> true);
        f.service.book("U1", "SH1", List.of("A1"));
        assertThrows(IllegalStateException.class,
                () -> f.service.book("U2", "SH1", List.of("A1")));
    }

    @Test
    void releasesSeatsWhenPaymentFails() {
        Fixture f = fixture((user, amount) -> false);
        assertThrows(IllegalStateException.class,
                () -> f.service.book("U1", "SH1", List.of("A1")));
        assertTrue(f.show.getAvailableSeatIds().contains("A1"));
    }

    @Test
    void cancellationReleasesSeats() {
        Fixture f = fixture((user, amount) -> true);
        Booking booking = f.service.book("U1", "SH1", List.of("A1"));
        assertTrue(f.service.cancel("U1", booking.getId()));
        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
        assertTrue(f.show.getAvailableSeatIds().contains("A1"));
    }

    @Test
    void anotherUserCannotCancelBooking() {
        Fixture f = fixture((user, amount) -> true);
        Booking booking = f.service.book("U1", "SH1", List.of("A1"));
        assertFalse(f.service.cancel("U2", booking.getId()));
    }
}
