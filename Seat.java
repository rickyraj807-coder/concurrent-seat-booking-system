import java.util.concurrent.locks.ReentrantLock;

public class Seat {
    private final int seatNumber;
    private String bookedBy;                 // null means the seat is free
    private final ReentrantLock lock = new ReentrantLock();   // one lock per seat

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public ReentrantLock getLock() {
        return lock;
    }

    public boolean isBooked() {
        return bookedBy != null;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public void book(String user) {
        this.bookedBy = user;
    }

    public void cancel() {
        this.bookedBy = null;
    }
}
