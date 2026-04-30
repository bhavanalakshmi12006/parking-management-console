import java.util.*;
import java.io.*;

class ParkingService implements ParkingPolicy {
    private List<Vehicle> vehicles = new ArrayList<>();

    void parkVehicle(Vehicle v) {
        try {
            if (v.hours > MAX_HOURS) {
                throw new Exception("Parking hours exceed limit!");
            }

            vehicles.add(v);
            System.out.println("Vehicle parked successfully.");

            FileWriter fw = new FileWriter("parking.txt", true);
            fw.write(v.vehicleId + "," + v.vehicleNumber + "," + v.hours + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    void removeVehicle(int id) {
        try {
            Iterator<Vehicle> it = vehicles.iterator();
            boolean found = false;

            while (it.hasNext()) {
                Vehicle v = it.next();
                if (v.vehicleId == id) {
                    it.remove();
                    found = true;
                    System.out.println("Vehicle removed successfully.");
                    break;
                }
            }

            if (!found) {
                throw new Exception("Vehicle not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    void displayVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
            return;
        }

        for (Vehicle v : vehicles) {
            v.displayVehicle();
            System.out.println("Parking Fee: Rs." + FeeCalculator.calculateFee(v));
            System.out.println("----------------------");
        }
    }

    public void displayRules() {
        System.out.println("Maximum parking hours allowed: " + MAX_HOURS);
    }
}