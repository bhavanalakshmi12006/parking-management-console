class Receipt {
    void printReceipt(Vehicle v) {
        System.out.println("Receipt ID: " + v.vehicleId);
        System.out.println("Total Fee: Rs." + FeeCalculator.calculateFee(v));
    }
}