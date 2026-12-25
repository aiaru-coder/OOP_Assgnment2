public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles, Driver driver) {
        super(brand, year, driver);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }
    @Override
    public void startEngine() {
        System.out.println(brand + " truck diesel engine started.");
    }
    @Override
    public void stopEngine() {
        System.out.println(brand + " truck engine shut down.");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity + " tons | Axles: " + numAxles);
    }
}
