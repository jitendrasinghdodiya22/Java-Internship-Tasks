import java.util.ArrayList;
import java.util.Scanner;

class Room {

    int roomNumber;
    String category;
    boolean booked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.booked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        while (true) {

            System.out.println("\n----- Hotel Reservation System -----");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    for (Room room : rooms) {

                        System.out.println(
                                "Room " + room.roomNumber +
                                " | " + room.category +
                                " | " + (room.booked ? "Booked" : "Available"));
                    }

                    break;

                case 2:

                    System.out.print("Enter room number: ");
                    int bookRoom = sc.nextInt();

                    boolean found = false;

                    for (Room room : rooms) {

                        if (room.roomNumber == bookRoom) {

                            found = true;

                            if (!room.booked) {
                                room.booked = true;
                                System.out.println("Room booked successfully.");
                            } else {
                                System.out.println("Room already booked.");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Room not found.");
                    }

                    break;

                case 3:

                    System.out.print("Enter room number to cancel booking: ");
                    int cancelRoom = sc.nextInt();

                    for (Room room : rooms) {

                        if (room.roomNumber == cancelRoom) {

                            if (room.booked) {
                                room.booked = false;
                                System.out.println("Booking cancelled.");
                            } else {
                                System.out.println("Room is already available.");
                            }
                        }
                    }

                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
