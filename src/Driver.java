/** A driver can be shared by several vehicles, demonstrating aggregation. */
public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Driver name must not be empty.");
        }
        if (licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("License number must not be empty.");
        }
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " (license " + licenseNumber + ")");
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
