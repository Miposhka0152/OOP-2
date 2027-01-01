/** A truck adds cargo capacity and axle count to the common vehicle data. */
public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (!Double.isFinite(capacity) || capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be a positive finite number.");
        }
        if (numAxles <= 0) {
            throw new IllegalArgumentException("Axle count must be positive.");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        getEngine().start("Truck " + brand);
    }

    @Override
    public void stopEngine() {
        getEngine().stop("Truck " + brand);
    }

    @Override
    public void displayInfo() {
        System.out.println("Truck | brand=" + brand + ", year=" + year
                + ", capacity=" + capacity + " tonnes, axles=" + numAxles);
    }
}
