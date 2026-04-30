class Vehicle {
    protected int vehicleId;
    protected String vehicleNumber;
    protected int hours;

    Vehicle(int id, String number, int hours) {
        this.vehicleId = id;
        this.vehicleNumber = number;
        this.hours = hours;
    }

    void displayVehicle() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Hours Parked: " + hours);
    }
}