import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Room {
    private int roomNumber;
    private String type;
    private double price;
    private boolean isBooked;

    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isBooked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    @Override
    public String toString() {
        return "Room No: " + roomNumber +
                ", Type: " + type +
                ", Price: " + price +
                ", Booked: " + (isBooked ? "Yes" : "No");
    }
}

class Booking {
    private String customerName;
    private int roomNumber;
    private int days;
    private double totalCost;

    public Booking(String customerName, int roomNumber, int days, double totalCost) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.days = days;
        this.totalCost = totalCost;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getDays() {
        return days;
    }

    public double getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                ", Room No: " + roomNumber +
                ", Days: " + days +
                ", Total Cost: " + totalCost;
    }
}

class HotelService {
    private final List<Room> rooms = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : rooms) {
            if (!r.isBooked()) {
                available.add(r);
            }
        }
        return available;
    }

    public boolean bookRoom(String customerName, int roomNumber, int days) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && !r.isBooked()) {
                double totalCost = r.getPrice() * days;
                r.setBooked(true);
                bookings.add(new Booking(customerName, roomNumber, days, totalCost));
                return true;
            }
        }
        return false;
    }

    public boolean cancelBooking(int roomNumber) {
        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber) {
                for (Room r : rooms) {
                    if (r.getRoomNumber() == roomNumber) {
                        r.setBooked(false);
                        break;
                    }
                }
                bookings.remove(booking);
                return true;
            }
        }
        return false;
    }

    public Booking searchBooking(String customerName) {
        for (Booking b : bookings) {
            if (b.getCustomerName().equalsIgnoreCase(customerName)) {
                return b;
            }
        }
        return null;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }
}



public class HotelReservation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelService hotel = new HotelService();

        int choice;

        do {
            System.out.println("\n========= HOTEL RESERVATION SYSTEM =========");
            System.out.println("1. Add Room");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Search Booking");
            System.out.println("6. View All Bookings");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Room Type (Single/Double/Suite): ");
                    String type = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    hotel.addRoom(new Room(roomNo, type, price));
                    System.out.println("Room Added Successfully!");
                    break;

                case 2:
                    System.out.println("\nAvailable Rooms:");
                    hotel.getAvailableRooms().forEach(System.out::println);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Room Number to Book: ");
                    int rNo = sc.nextInt();

                    System.out.print("Enter No. of Days: ");
                    int days = sc.nextInt();

                    if (hotel.bookRoom(name, rNo, days))
                        System.out.println("Room Booked Successfully!");
                    else
                        System.out.println("Room is not available!");
                    break;

                case 4:
                    System.out.print("Enter Room Number to Cancel Booking: ");
                    int cancelRoom = sc.nextInt();

                    if (hotel.cancelBooking(cancelRoom))
                        System.out.println("Booking Cancelled Successfully!");
                    else
                        System.out.println("Booking not found!");
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();

                    Booking booking = hotel.searchBooking(cname);
                    if (booking != null)
                        System.out.println("Booking Found: " + booking);
                    else
                        System.out.println("No booking found!");
                    break;

                case 6:
                    System.out.println("\nAll Bookings:");
                    hotel.getAllBookings().forEach(System.out::println);
                    break;

                case 7:
                    System.out.println("Exiting... Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();

    }
}