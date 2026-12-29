# Concurrent Seat Booking System

Console-based Java application that prevents double booking when multiple users try to book the same seat at the same time.

## Features
- View available seats
- Book and cancel seats (only the user who booked a seat can cancel it)
- View booking history
- One lock (`ReentrantLock`) per seat, so users booking different seats do not block each other
- Collections: `LinkedHashMap` for seats, synchronized `List` for history
- Custom exceptions: `SeatNotFoundException`, `SeatAlreadyBookedException`, `BookingNotFoundException`
- `ConcurrencyTest`: 50 simulated users book one seat together; exactly 1 succeeds, 49 are rejected

## How to run
```
javac *.java
java Main              # interactive menu
java ConcurrencyTest   # 50-user concurrency test
```
