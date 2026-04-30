import java.util.*;

public class ParkingManagementApp {
    static Scanner sc = new Scanner(System.in);
    static ParkingService service = new ParkingService();

    static void menu() {
        System.out.println("\n--- Parking Management System ---");
        System.out.println("1. Park Vehicle");
        System.out.println("2. Remove Vehicle");
        System.out.println("3. Display Parked Vehicles");
        System.out.println("4. Display Parking Rules");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {
        while (true) {
            try {
                menu();
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Vehicle Type (1-TwoWheeler, 2-FourWheeler): ");
                        int type = sc.nextInt();

                        System.out.print("Vehicle ID: ");
                        int id = sc.nextInt();

                        System.out.print("Vehicle Number: ");
                        String number = sc.next();

                        System.out.print("Hours: ");
                        int hours = sc.nextInt();

                        Vehicle v;
                        if (type == 1)
                            v = new TwoWheeler(id, number, hours);
                        else
                            v = new FourWheeler(id, number, hours);

                        service.parkVehicle(v);
                        new Receipt().printReceipt(v);
                        break;

                    case 2:
                        System.out.print("Enter Vehicle ID: ");
                        service.removeVehicle(sc.nextInt());
                        break;

                    case 3:
                        service.displayVehicles();
                        break;

                    case 4:
                        service.displayRules();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter correct data.");
                sc.nextLine();
            }
        }
    }
}