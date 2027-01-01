/** A car adds door count and fuel type to the common vehicle data. */
public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0) {
            throw new IllegalArgumentException("Door count must be positive.");
        }
        if (fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("Fuel type must not be empty.");
        }
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        getEngine().start("Car " + brand);
    }

    @Override
    public void stopEngine() {
        getEngine().stop("Car " + brand);
    }

    @Override
    public void displayInfo() {
        System.out.println("Car | brand=" + brand + ", year=" + year
                + ", doors=" + doors + ", fuel=" + fuelType);
    }
}
