class Bus extends Vehicle implements Servicable {
    private int passengerCapacity;
    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }
    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.08) + (passengerCapacity * 20);
    }
    @Override
    public void performService() {
        System.out.println("Bus service: Brake check for " + passengerCapacity + " passengers.");
    }
    @Override
    public int getServiceIntervalKm() {
        return 30000;
    }
    @Override
    public String toString() {
        return super.toString() + ", Place: " + passengerCapacity;
    }
}
