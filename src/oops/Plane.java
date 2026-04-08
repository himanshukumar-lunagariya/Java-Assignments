package oops;

public class Plane implements Vehicle{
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
        Plane plane = new Plane();
        plane.make("Boeing");
        plane.model("787 Dream-liner");
        System.out.println("Plane make is: " + plane.make);
        System.out.println("Plane model is: " + plane.model);
    }
}
