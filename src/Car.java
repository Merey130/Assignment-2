class Car extends Vehicle implements Servicable {
    private int numberOfDoors;
    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }
    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.05 + numberOfDoors * 50);
    }
    @Override
    public void performService() {
        System.out.println("Car service: check oil and all " + numberOfDoors + " doors.");
    }
    @Override
    public int getServiceIntervalKm() {
        return 15000;
    }
}