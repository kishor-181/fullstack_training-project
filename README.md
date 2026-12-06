# Movie Booking System – Low-Level Design (Java)

A simple, extensible movie ticket booking system built with Java 17 and object-oriented design. It demonstrates movie/show management, seat selection, price calculation, payment abstraction, booking confirmation, cancellation, and prevention of double booking.

## Features

- Movie, theatre, screen, seat, and show domain models.
- Regular and premium seat pricing.
- View available seats for a show.
- Book one or more seats.
- Atomic seat reservation to prevent double booking.
- Payment gateway interface with a demo implementation.
- Release reserved seats if payment fails.
- Cancel a confirmed booking and release its seats.
- JUnit tests for core booking scenarios.

## Project structure

```text
Movie-Booking-System-LLD/
├── src/
│   ├── main/java/com/example/moviebooking/
│   │   ├── MovieBookingApplication.java
│   │   ├── model/
│   │   │   ├── Movie.java
│   │   │   ├── Theatre.java
│   │   │   ├── Screen.java
│   │   │   ├── Seat.java
│   │   │   ├── Show.java
│   │   │   ├── Booking.java
│   │   │   ├── SeatType.java
│   │   │   ├── SeatStatus.java
│   │   │   └── BookingStatus.java
│   │   ├── payment/
│   │   │   ├── PaymentGateway.java
│   │   │   └── DemoPaymentGateway.java
│   │   └── service/
│   │       └── BookingService.java
│   └── test/java/com/example/moviebooking/
│       └── BookingServiceTest.java
├── pom.xml
├── .gitignore
└── README.md
```

## Main LLD classes

| Class | Responsibility |
|---|---|
| Movie | Stores movie information |
| Theatre | Stores theatre information and screens |
| Screen | Owns the seats available in a screen |
| Seat | Stores seat row, number, and type |
| Show | Connects a movie, theatre, screen, time, prices, and seat availability |
| Booking | Stores booking details and status |
| BookingService | Handles booking, cancellation, and validation |
| PaymentGateway | Abstraction for payment processing |

## Booking flow

```text
User selects a show
        |
View available seats
        |
Select seats
        |
Validate seat IDs and calculate price
        |
Reserve all seats atomically
        |
Process payment
    /          \
Success       Failure
  |              |
Create         Release seats
booking        and return error
  |
Show confirmation
```

## Technologies

- Java 17+
- Maven
- JUnit 5
- Collections Framework
- OOP, encapsulation, abstraction, and composition

## Run locally

Check Java and Maven:

```bash
java -version
mvn -version
```

Compile:

```bash
mvn clean compile
```

Run tests:

```bash
mvn test
```

Run the demo:

```bash
mvn exec:java -Dexec.mainClass="com.example.moviebooking.MovieBookingApplication"
```

If the Maven exec command is unavailable, run `MovieBookingApplication.java` directly from IntelliJ or VS Code after importing the Maven project.

## Example output

```text
Movie: The Example Movie (Tamil, 150 mins)
Theatre: Example Cinemas, Coimbatore
Available seats: [A1, A2, B1, B2]
Payment successful for USER-101: Rs. 400.00
Booking confirmed: Booking{...}
Available seats after booking: [A2, B2]
Booking cancelled: true
Available seats after cancellation: [A1, A2, B1, B2]
```

## Important design decisions

1. `Show.reserveSeats()` is synchronized and reserves all requested seats only when every seat is available.
2. `BookingService` reserves seats before payment. If payment fails or throws an exception, it releases the seats.
3. `PaymentGateway` is an interface, so a real payment provider can replace the demo implementation.
4. `BookingService` uses in-memory maps for this learning project. A production system should use a database transaction, persistent repositories, payment idempotency, and temporary seat-hold expiry.
5. Cancellation here releases seats immediately. Real services should apply cancellation windows, refund processing, and cancellation fees.

## GitHub upload

1. Create a new empty GitHub repository named `Movie-Booking-System-LLD`.
2. Extract this ZIP file.
3. Open a terminal in the extracted project folder.
4. Run:

```bash
git init
git add .
git commit -m "Build movie booking system using Java LLD"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/Movie-Booking-System-LLD.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

For future updates:

```bash
git add .
git commit -m "Improve movie booking system"
git push
```

## Future enhancements

- Search movies by city, language, and genre.
- List multiple shows by date.
- Temporary seat lock with expiry.
- Real payment integration and refunds.
- Database persistence using MySQL or MongoDB.
- REST APIs using Spring Boot.
- Admin and customer roles.
- Notifications by email or SMS.
