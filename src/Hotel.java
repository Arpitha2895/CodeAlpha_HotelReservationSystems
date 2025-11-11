import java.util.ArrayList;

public class Hotel {
    private ArrayList<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1;

    public void bookRoom(String customerName, String roomType) {
        Booking newBooking = new Booking(customerName, roomType, nextBookingId++);
        bookings.add(newBooking);
        System.out.println(" Room booked successfully!");
        System.out.println(newBooking);
    }

    public void cancelBooking(int bookingId) {
        boolean found = false;
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                bookings.remove(b);
                System.out.println(" Booking cancelled successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Booking ID not found!");
        }
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            System.out.println("Current Bookings:");
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }
}
