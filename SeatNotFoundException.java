public class SeatNotFoundException extends Exception {
    public SeatNotFoundException(int seatNumber) {
        super("Seat " + seatNumber + " does not exist.");
    }
}
