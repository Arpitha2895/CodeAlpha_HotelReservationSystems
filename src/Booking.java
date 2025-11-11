public class Booking {
    private String customerName;
    private String roomType;
    private int bookingId;

    public Booking(String customerName, String roomType, int bookingId) {
        this.customerName = customerName;
        this.roomType = roomType;
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getBookingId() {
        return bookingId;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId + " | Name: " + customerName + " | Room Type: " + roomType;
    }
}
