package hotel;

public class Booking {
    private static int idCounter = 1000;

    private int bookingId;
    private String guestName;
    private int roomNumber;
    private int nights;
    private double totalAmount;
    private boolean isPaid;

    public Booking(String guestName, int roomNumber, int nights, double totalAmount) {
        this.bookingId   = idCounter++;
        this.guestName   = guestName;
        this.roomNumber  = roomNumber;
        this.nights      = nights;
        this.totalAmount = totalAmount;
        this.isPaid      = false;
    }
    public int    getBookingId()    { return bookingId; }
    public String getGuestName()    { return guestName; }
    public int    getRoomNumber()   { return roomNumber; }
    public int    getNights()       { return nights; }
    public double getTotalAmount()  { return totalAmount; }
    public boolean isPaid()         { return isPaid; }

    public void setPaid(boolean paid) { this.isPaid = paid; }

    @Override
    public String toString() {
        return String.format(
            "Booking ID : %d%n" +
            "Guest Name : %s%n" +
            "Room No.   : %d%n" +
            "Nights     : %d%n" +
            "Total      : Rs. %.2f%n" +
            "Payment    : %s",
            bookingId, guestName, roomNumber,
            nights, totalAmount,
            isPaid ? "PAID" : "PENDING"
        );
    }
}
