import java.util.Scanner;

class Room {
    int roomNo;
    String category;
    boolean booked;

    Room(int roomNo, String category) {
        this.roomNo = roomNo;
        this.category = category;
        this.booked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Room[] rooms = {
                new Room(101, "Standard"),
                new Room(102, "Deluxe"),
                new Room(103, "Suite")
            };
            
            int choice;
            
            do {
                System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
                System.out.println("1. View Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Cancel Booking");
                System.out.println("4. Exit");
                
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                
                switch(choice) {
                    
                    case 1 -> {
                        System.out.println("\nAvailable Rooms:");
                        
                        for(Room r : rooms) {
                            String status = r.booked ? "Booked" : "Available";
                            
                            System.out.println(
                                    "Room No: " + r.roomNo +
                                            " | Category: " + r.category +
                                            " | Status: " + status);
                        }
                    }
                        
                    case 2 -> {
                        System.out.print("Enter room number to book: ");
                        int bookRoom = sc.nextInt();
                        
                        boolean found = false;
                        
                        for(Room r : rooms) {
                            if(r.roomNo == bookRoom) {
                                
                                found = true;
                                
                                if(!r.booked) {
                                    
                                    System.out.print(
                                            "Enter payment amount: ₹");
                                    double payment = sc.nextDouble();
                                    
                                    r.booked = true;
                                    
                                    System.out.println(
                                            "Payment Successful: ₹" + payment);
                                    
                                    System.out.println(
                                            "Room Booked Successfully!");
                                }
                                else {
                                    System.out.println(
                                            "Room already booked!");
                                }
                            }
                        }
                        
                        if(!found)
                            System.out.println("Room not found!");
                    }
                        
                    case 3 -> {
                        System.out.print(
                                "Enter room number to cancel: ");
                        
                        int cancelRoom = sc.nextInt();
                        
                        for(Room r : rooms) {
                            
                            if(r.roomNo == cancelRoom) {
                                
                                if(r.booked) {
                                    
                                    r.booked = false;
                                    
                                    System.out.println(
                                            "Booking Cancelled!");
                                }
                                else {
                                    System.out.println(
                                            "Room not booked!");
                                }
                            }
                        }
                    }
                        
                    case 4 -> System.out.println("Exiting...");
                        
                    default -> System.out.println("Invalid Choice");
                }
                
            } while(choice != 4);
        }
    }
}