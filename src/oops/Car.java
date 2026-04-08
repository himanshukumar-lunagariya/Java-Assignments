/* Create an interface Vehicle and implement it in different classes. */

package oops;

public class Car implements Vehicle{
    private String make;
    private String model;

    @Override
    public void make(String make) {
        this.make = make;
    }

    @Override
    public void model(String model) {
        this.model = model;
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.make("Honda");
        car.model("CR-V");
        System.out.println("Car make is: " + car.make);
        System.out.println("Car model is: " + car.model);
    }
}
