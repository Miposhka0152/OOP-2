/** A motorcycle records whether it has a sidecar. */
public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        getEngine().start("Motorcycle " + brand);
    }

    @Override
    public void stopEngine() {
        getEngine().stop("Motorcycle " + brand);
    }

    @Override
    public void displayInfo() {
        System.out.println("Motorcycle | brand=" + brand + ", year=" + year
                + ", sidecar=" + (hasSidecar ? "yes" : "no"));
    }
}
