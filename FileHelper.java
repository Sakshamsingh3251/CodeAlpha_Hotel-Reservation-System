package hotel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHelper {

    private static final String FILE = "bookings.txt";

    public static void saveBookings(List<Booking> bookings) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Booking b : bookings) {
                pw.printf("%d,%s,%d,%d,%.2f,%b%n",
                        b.getBookingId(), b.getGuestName(),
                        b.getRoomNumber(), b.getNights(),
                        b.getTotalAmount(), b.isPaid());
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save bookings - " + e.getMessage());
        }
    }

    public static List<Booking> loadBookings() {
        List<Booking> list = new ArrayList<>();
        File file = new File(FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length < 6) continue;

                Booking b = new Booking(p[1], Integer.parseInt(p[2]),
                        Integer.parseInt(p[3]), Double.parseDouble(p[4]));
                b.setPaid(Boolean.parseBoolean(p[5]));
                list.add(b);
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load bookings - " + e.getMessage());
        }
        return list;
    }
}
