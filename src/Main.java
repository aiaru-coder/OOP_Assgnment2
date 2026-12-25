public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Altynay Aitbayeva", "KZ-102938");
        Driver driver2 = new Driver("Aiaru Talgat", "KZ-445566");

        Car car = new Car("Toyota Camry", 2022, 4, "Petrol", driver1);
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2023, false, driver1);
        Truck truck = new Truck("BMW X5", 2025, 25.5, 4, driver2);
        Car unassignedCar = new Car("Kia K5", 2021, 4, "Hybrid", null);

        Vehicle[] vehicles = {car, motorcycle, truck, unassignedCar};

        for (Vehicle v : vehicles) {
            System.out.println("----------------------------------------");
            v.startEngine();
            v.displayInfo();
            v.showDriver();
            v.stopEngine();
        }
    }
}