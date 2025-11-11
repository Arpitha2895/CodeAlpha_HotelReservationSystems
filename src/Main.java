import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        int choice;
        do {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. Book Room");
            System.out.println("2. Cancel Booking");
            System.out.println("3. View All Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.next();
                    System.out.print("Enter room type (Standard/Deluxe/Suite): ");
                    String room = sc.next();
                    hotel.bookRoom(name, room);
                    break;

                case 2:
                    System.out.print("Enter booking ID to cancel: ");
                    int id = sc.nextInt();
                    hotel.cancelBooking(id);
                    break;

                case 3:
                    hotel.viewBookings();
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);
        sc.close();
    }
}
