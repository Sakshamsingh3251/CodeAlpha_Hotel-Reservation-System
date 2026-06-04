package hotel;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private List<Room>    rooms    = new ArrayList<>();
    private List<Booking> bookings;

    public Hotel() {
        initRooms();
        bookings = FileHelper.loadBookings();
        for (Booking b : bookings) {
            Room r = findRoom(b.getRoomNumber());
            if (r != null) r.setAvailable(false);
        }
    }

    private void initRooms() {
        for (int i = 101; i <= 104; i++) rooms.add(new Room(i, "Standard", 1500));

        for (int i = 201; i <= 203; i++) rooms.add(new Room(i, "Deluxe",   2500));

        for (int i = 301; i <= 302; i++) rooms.add(new Room(i, "Suite",    5000));
    }


    public Room findRoom(int number) {
        for (Room r : rooms)
            if (r.getRoomNumber() == number) return r;
        return null;
    }

    public List<Room> getAvailableRooms(String category) {
        List<Room> result = new ArrayList<>();
        for (Room r : rooms)
            if (r.isAvailable() &&
               (category == null || r.getCategory().equalsIgnoreCase(category)))
                result.add(r);
        return result;
    }

    public List<Room> getAllRooms() { return rooms; }
    public Booking bookRoom(String guestName, int roomNumber, int nights) {
        Room r = findRoom(roomNumber);
        if (r == null || !r.isAvailable()) return null;

        double total = r.getPricePerNight() * nights;
        Booking b = new Booking(guestName, roomNumber, nights, total);
        r.setAvailable(false);
        bookings.add(b);
        FileHelper.saveBookings(bookings);
        return b;
    }

    public boolean cancelBooking(int bookingId) {
        Booking found = findBooking(bookingId);
        if (found == null) return false;

        Room r = findRoom(found.getRoomNumber());
        if (r != null) r.setAvailable(true);
        bookings.remove(found);
        FileHelper.saveBookings(bookings);
        return true;
    }
    public boolean processPayment(int bookingId) {
        Booking b = findBooking(bookingId);
        if (b == null || b.isPaid()) return false;
        b.setPaid(true);
        FileHelper.saveBookings(bookings);
        return true;
    }

    public Booking findBooking(int bookingId) {
        for (Booking b : bookings)
            if (b.getBookingId() == bookingId) return b;
        return null;
    }

    public List<Booking> getAllBookings() { return bookings; }
}
