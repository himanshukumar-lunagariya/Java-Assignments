/* Implement method overloading with different parameter types. */

package oops;

public class MethodOverloading {
    private String make;
    private boolean engine;

    public void car() {
    }

    public void car(String make) {
        this.make = make;
        System.out.println("Car Manufacturer: " + make);
    }

    public void car(boolean engine) {
        this.engine = engine;
        System.out.println("Engine is Running: " + engine);
    }

    public static void main(String[] args) {
        MethodOverloading object = new MethodOverloading();
        object.car();
        object.car("Hyundai");
        object.car(true);
    }
}
