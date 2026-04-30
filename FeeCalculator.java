class FeeCalculator {
    static double calculateFee(Vehicle v) {
        if (v instanceof TwoWheeler)
            return v.hours * 20;
        else
            return v.hours * 40;
    }
}