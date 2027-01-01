/**
 * A small engine owned by a single Vehicle. Package-private access keeps this
 * implementation detail inside the application's default package.
 */
final class Engine {
    private boolean running;

    void start(String vehicleName) {
        if (!running) {
            running = true;
            System.out.println(vehicleName + " engine started.");
        } else {
            System.out.println(vehicleName + " engine is already running.");
        }
    }

    void stop(String vehicleName) {
        if (running) {
            running = false;
            System.out.println(vehicleName + " engine stopped.");
        } else {
            System.out.println(vehicleName + " engine is already stopped.");
        }
    }
}
