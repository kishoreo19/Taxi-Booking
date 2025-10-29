package taxiBooking;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) throws CloneNotSupportedException {
        boolean loop = true;
        Scanner s = new Scanner(System.in);

        while (loop) {
            System.out.println("\nChoose any one\n1. Book Taxi\n2. Display Details\n3. Exit");
            int n = s.nextInt();

            switch (n) {
                case 1 -> {
                    System.out.print("Enter Pickup Location (A-F): ");
                    char pickupLocation = s.next().toUpperCase().charAt(0);

                    System.out.print("Enter Drop Location (A-F): ");
                    char dropLocation = s.next().toUpperCase().charAt(0);

                    System.out.print("Enter Pickup Time (in 24hr format, e.g., 9 or 15): ");
                    int pickupTime = s.nextInt();

                    System.out.println(TaxiBooking.booking(pickupLocation, dropLocation, pickupTime));
                }

                case 2 -> TaxiBooking.display();

                case 3 -> {
                    loop = false;
                    System.out.println("\n🚖 Thank You for using the Taxi Booking System!");
                }

                default -> System.out.println("❌ Invalid option! Try again.");
            }
        }

        s.close();
    }
}
