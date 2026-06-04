package hotel;

import java.util.List;
import java.util.Scanner;
public class Main {

    static Scanner sc = new Scanner(System.in);
    static Hotel   hotel = new Hotel();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      HOTEL RESERVATION SYSTEM      ║");
        System.out.println("║         CodeAlpha Internship         ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> showAllRooms();
                case 2 -> searchAvailableRooms();
                case 3 -> makeBooking();
                case 4 -> cancelBooking();
                case 5 -> makePayment();
                case 6 -> viewBooking();
                case 7 -> viewAllBookings();
                case 0 -> { System.out.println("\nThank you! Goodbye. 👋"); running = false; }
                default -> System.out.println("❌ Invalid option. Try again.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n─────────────── MENU ───────────────");
        System.out.println(" 1. View All Rooms");
        System.out.println(" 2. Search Available Rooms");
        System.out.println(" 3. Make a Booking");
        System.out.println(" 4. Cancel a Booking");
        System.out.println(" 5. Make Payment");
        System.out.println(" 6. View Booking Details");
        System.out.println(" 7. View All Bookings");
        System.out.println(" 0. Exit");
        System.out.println("────────────────────────────────────");
    }

    static void showAllRooms() {
        System.out.println("\n📋 ALL ROOMS:");
        System.out.println("─".repeat(55));
        for (Room r : hotel.getAllRooms())
            System.out.println(r);
    }

    static void searchAvailableRooms() {
        System.out.println("\nFilter by category (Standard / Deluxe / Suite) or press Enter for all: ");
        String cat = sc.nextLine().trim();
        List<Room> rooms = hotel.getAvailableRooms(cat.isEmpty() ? null : cat);
        if (rooms.isEmpty()) {
            System.out.println("❌ No available rooms found.");
        } else {
            System.out.println("\n✅ Available Rooms:");
            System.out.println("─".repeat(55));
            rooms.forEach(System.out::println);
        }
    }

    static void makeBooking() {
        System.out.println("\n── New Booking ──");
        System.out.print("Guest Name  : ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }

        showAllRooms();
        int roomNo = readInt("Room Number : ");
        int nights = readInt("Nights      : ");
        if (nights <= 0) { System.out.println("Nights must be > 0."); return; }

        Booking b = hotel.bookRoom(name, roomNo, nights);
        if (b == null) {
            System.out.println("❌ Room not found or already booked.");
        } else {
            System.out.println("\n✅ Booking Confirmed!");
            System.out.println("─".repeat(35));
            System.out.println(b);
            System.out.println("─".repeat(35));
            System.out.println("💡 Note your Booking ID to make payment.");
        }
    }

    static void cancelBooking() {
        int id = readInt("\nEnter Booking ID to cancel: ");
        Booking b = hotel.findBooking(id);
        if (b == null) { System.out.println("❌ Booking not found."); return; }

        System.out.println(b);
        System.out.print("Confirm cancel? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            hotel.cancelBooking(id);
            System.out.println("✅ Booking cancelled and room is now available.");
        } else {
            System.out.println("Cancellation aborted.");
        }
    }

    static void makePayment() {
        int id = readInt("\nEnter Booking ID to pay: ");
        Booking b = hotel.findBooking(id);
        if (b == null) { System.out.println("❌ Booking not found."); return; }
        if (b.isPaid()) { System.out.println("ℹ️  Already paid."); return; }

        System.out.printf("Total amount due: Rs. %.2f%n", b.getTotalAmount());
        System.out.print("Proceed with payment? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            hotel.processPayment(id);
            System.out.println("✅ Payment successful! Enjoy your stay. 🎉");
        }
    }

    static void viewBooking() {
        int id = readInt("\nEnter Booking ID: ");
        Booking b = hotel.findBooking(id);
        if (b == null) { System.out.println("❌ Booking not found."); return; }
        System.out.println("\n── Booking Details ──");
        System.out.println(b);
    }

    static void viewAllBookings() {
        List<Booking> all = hotel.getAllBookings();
        if (all.isEmpty()) {
            System.out.println("ℹ️  No bookings yet.");
            return;
        }
        System.out.println("\n📋 ALL BOOKINGS:");
        System.out.println("─".repeat(40));
        for (Booking b : all) {
            System.out.println(b);
            System.out.println("─".repeat(40));
        }
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
