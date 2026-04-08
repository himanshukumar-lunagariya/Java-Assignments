/* Demonstrate inheritance using a base class Animal and derived classes. */

package oops;

public class Dog extends Animal {

    @Override
    public void name() {
        name = "Dog";
        System.out.println("Animal name is " +name);
    }

    @Override
    public void legs() {
        legs = 4;
        System.out.println("Dog has " +legs+ " legs");
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.name();;
        dog.legs();
    }
}
