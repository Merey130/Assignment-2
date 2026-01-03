public class Main {
    public static void main(String[] args) {
        Servicable s1 = new Car("Lexus", 2025, 256000.0, 4);
        Servicable s2 = new Bus("Volvo Bus", 2018, 60000.0, 50);

        System.out.println("Service check");
        s1.performService();
        System.out.println("Interval: " + s1.getServiceIntervalKm() + " km");
        s2.performService();
        System.out.println("Interval: " + s2.getServiceIntervalKm() + " km");
        FleetApp app = new FleetApp();
        app.run();
    }

}
