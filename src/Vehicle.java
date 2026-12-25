public abstract class Vehicle {
    protected String brand;
    protected int year;
    protected Driver driver;

    public Vehicle(String brand, int year, Driver driver) {
        this.brand = (brand == null || brand.isBlank()) ? "Unknown" : brand;
        this.year = year;
        this.driver = driver;
    }
    public void setDriver(Driver driver) {
        this.driver = driver;
    }
    public Driver getDriver() {
        return driver;
    }
    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
    public void showDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: No driver assigned");
        }
    }
}