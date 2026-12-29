import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BookingSystem {
    private final Map<Integer, Seat> seats = new LinkedHashMap<>();
    private final List<String> history = Collections.synchronizedList(new ArrayList<>());
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    public BookingSystem(int totalSeats) {
        for (int i = 1; i <= totalSeats; i++) {
            seats.put(i, new Seat(i));
        }
    }

    private Seat findSeat(int seatNumber) throws SeatNotFoundException {
        Seat seat = seats.get(seatNumber);
        if (seat == null) {
            throw new SeatNotFoundException(seatNumber);
        }
        return seat;
    }

    // Only one thread at a time can book a given seat (lock is per seat).
    public void bookSeat(String user, int seatNumber)
            throws SeatNotFoundException, SeatAlreadyBookedException {
        Seat seat = findSeat(seatNumber);
        seat.getLock().lock();
        try {
            if (seat.isBooked()) {
                addHistory("FAILED BOOK   | " + user + " | Seat " + seatNumber + " (already booked)");
                throw new SeatAlreadyBookedException(seatNumber);
            }
            seat.book(user);
            addHistory("BOOKED        | " + user + " | Seat " + seatNumber);
        } finally {
            seat.getLock().unlock();
        }
    }

    public void cancelSeat(String user, int seatNumber)
            throws SeatNotFoundException, BookingNotFoundException {
        Seat seat = findSeat(seatNumber);
        seat.getLock().lock();
        try {
            if (!seat.isBooked()) {
                throw new BookingNotFoundException("Seat " + seatNumber + " is not booked.");
            }
            if (!seat.getBookedBy().equalsIgnoreCase(user)) {
                throw new BookingNotFoundException(
                        "Seat " + seatNumber + " was not booked by " + user + ".");
            }
            seat.cancel();
            addHistory("CANCELLED     | " + user + " | Seat " + seatNumber);
        } finally {
            seat.getLock().unlock();
        }
    }

    public List<Integer> getAvailableSeats() {
        List<Integer> available = new ArrayList<>();
        for (Seat seat : seats.values()) {
            if (!seat.isBooked()) {
                available.add(seat.getSeatNumber());
            }
        }
        return available;
    }

    public int countBooked() {
        return seats.size() - getAvailableSeats().size();
    }

    public void viewAvailableSeats() {
        List<Integer> available = getAvailableSeats();
        System.out.println("Available seats (" + available.size() + "/" + seats.size() + "): " + available);
    }

    public void viewBookingHistory() {
        if (history.isEmpty()) {
            System.out.println("No booking history yet.");
            return;
        }
        synchronized (history) {
            for (String entry : history) {
                System.out.println(entry);
            }
        }
    }

    public List<String> getHistory() {
        return history;
    }

    private void addHistory(String text) {
        history.add("[" + LocalDateTime.now().format(TIME) + "] " + text);
    }
}
