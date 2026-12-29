import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

// Simulates 50 users trying to book the SAME seat at the same moment.
public class ConcurrencyTest {
    public static void main(String[] args) throws InterruptedException {
        final int USERS = 50;
        final int SEAT = 5;

        BookingSystem system = new BookingSystem(10);
        ExecutorService pool = Executors.newFixedThreadPool(USERS);
        CountDownLatch ready = new CountDownLatch(USERS);
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger success = new AtomicInteger();
        AtomicInteger failed = new AtomicInteger();

        for (int i = 1; i <= USERS; i++) {
            final String user = "User" + i;
            pool.submit(() -> {
                ready.countDown();
                try {
                    start.await();                 // all users start together
                    system.bookSeat(user, SEAT);
                    success.incrementAndGet();
                } catch (SeatAlreadyBookedException e) {
                    failed.incrementAndGet();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        ready.await();
        start.countDown();
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Users trying to book seat " + SEAT + " : " + USERS);
        System.out.println("Successful bookings : " + success.get());
        System.out.println("Rejected (already booked) : " + failed.get());
        System.out.println(success.get() == 1 && failed.get() == USERS - 1
                ? "RESULT: PASS - no double booking"
                : "RESULT: FAIL - double booking happened");
    }
}
