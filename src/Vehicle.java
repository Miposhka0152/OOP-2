/** Common abstract parent for all vehicles in the management system. */
public abstract class Vehicle {
    protected final String brand;
    protected final int year;
    private final Engine engine;
    private Driver driver;

    protected Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand must not be empty.");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Year must be positive.");
        }
        this.brand = brand;
        this.year = year;
        this.engine = new Engine();
    }

    protected final Engine getEngine() {
        return engine;
    }

    public final void setDriver(Driver driver) {
        this.driver = driver;
    }

    public final Driver getDriver() {
        return driver;
    }

    /** Prints the associated driver's details, or a safe message if absent. */
    public final void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: No driver assigned.");
        } else {
            driver.displayDriverInfo();
        }
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public abstract void displayInfo();
}
