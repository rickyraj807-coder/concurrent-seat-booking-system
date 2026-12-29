import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookingSystem system = new BookingSystem(10);

        while (true) {
            System.out.println();
            System.out.println("===== SEAT BOOKING SYSTEM =====");
            System.out.println("1. View available seats");
            System.out.println("2. Book a seat");
            System.out.println("3. Cancel a seat");
            System.out.println("4. View booking history");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 5.");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        system.viewAvailableSeats();
                        break;
                    case 2:
                        System.out.print("Your name: ");
                        String bookUser = scanner.next();
                        System.out.print("Seat number: ");
                        int bookSeat = scanner.nextInt();
                        system.bookSeat(bookUser, bookSeat);
                        System.out.println("Seat " + bookSeat + " booked for " + bookUser + ".");
                        break;
                    case 3:
                        System.out.print("Your name: ");
                        String cancelUser = scanner.next();
                        System.out.print("Seat number: ");
                        int cancelSeat = scanner.nextInt();
                        system.cancelSeat(cancelUser, cancelSeat);
                        System.out.println("Seat " + cancelSeat + " cancelled.");
                        break;
                    case 4:
                        system.viewBookingHistory();
                        break;
                    case 5:
                        System.out.println("Thank you!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Enter 1 to 5.");
                }
            } catch (SeatNotFoundException | SeatAlreadyBookedException | BookingNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: seat number must be a number.");
                scanner.nextLine();
            }
        }
    }
}
