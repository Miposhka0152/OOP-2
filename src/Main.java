/** Runs a short demonstration of the vehicle management model. */
public class Main {
    public static void main(String[] args) {
        Driver sharedDriver = new Driver("Ayan", "261485");
        Driver secondDriver = new Driver("Dana", "D-2048");

        Car car = new Car("Toyota", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        car.setDriver(sharedDriver);
        motorcycle.setDriver(secondDriver);
        truck.setDriver(sharedDriver);

        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                System.out.println("Skipped an empty vehicle entry.");
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
