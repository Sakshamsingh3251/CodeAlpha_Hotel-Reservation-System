# 🏨 Hotel Reservation System
### CodeAlpha Java Internship — Task 4

---

## 📁 Project Structure

```
HotelReservationSystem/
└── src/
    └── hotel/
        ├── Main.java         ← Entry point (console menu)
        ├── Hotel.java        ← Core logic (OOP)
        ├── Room.java         ← Room model
        ├── Booking.java      ← Booking model
        └── FileHelper.java   ← File I/O (saves bookings.txt)
```

---

## ✅ Features Covered (as per Task 4 PDF)

| Requirement                          | Status |
|--------------------------------------|--------|
| Search, book, manage rooms           | ✅     |
| Room categories: Standard/Deluxe/Suite | ✅   |
| Make and cancel reservations         | ✅     |
| Payment simulation                   | ✅     |
| View booking details                 | ✅     |
| OOP (classes, encapsulation, methods)| ✅     |
| File I/O (bookings.txt persistence)  | ✅     |

---

## 🚀 How to Run

### Prerequisites
- Install **Java JDK 11 or above**
  - Download: https://www.oracle.com/java/technologies/downloads/
  - Or use: https://adoptium.net/

### Step 1 — Open Terminal / Command Prompt
Navigate to the project folder:
```
cd HotelReservationSystem
```

### Step 2 — Compile
```
javac -d out src/hotel/*.java
```
This creates compiled `.class` files in the `out/` folder.

### Step 3 — Run
```
java -cp out hotel.Main
```

### Step 4 — Use the Menu
```
╔══════════════════════════════════════╗
║    🏨  HOTEL RESERVATION SYSTEM      ║
║         CodeAlpha Internship          ║
╚══════════════════════════════════════╝

─────────────── MENU ───────────────
 1. View All Rooms
 2. Search Available Rooms
 3. Make a Booking
 4. Cancel a Booking
 5. Make Payment
 6. View Booking Details
 7. View All Bookings
 0. Exit
────────────────────────────────────
```

---

## 🏷️ Room Types & Prices

| Category | Room Numbers | Price/Night |
|----------|-------------|-------------|
| Standard | 101–104     | Rs. 1500    |
| Deluxe   | 201–203     | Rs. 2500    |
| Suite    | 301–302     | Rs. 5000    |

---

## 💾 Data Persistence
Bookings are automatically saved to `bookings.txt` in the same folder.
On restart, previous bookings are reloaded — rooms remain marked as booked.

---

## 📌 GitHub Upload Steps (for CodeAlpha submission)

1. Create a GitHub repo named: `CodeAlpha_HotelReservationSystem`
2. Upload all files from `src/hotel/` folder
3. Add this README.md
4. Submit the repo link via the CodeAlpha submission form

---

*Built with ❤️ for CodeAlpha Java Internship*
