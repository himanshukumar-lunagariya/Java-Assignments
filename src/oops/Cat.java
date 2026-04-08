/* Demonstrate inheritance using a base class Animal and derived classes. */

package oops;

public class Cat extends Animal {

    @Override
    public void name() {
        name = "Cat";
        System.out.println("Animal name is " +name);
    }

    @Override
    public void legs() {
        legs = 4;
        System.out.println("Cat has " +legs+ " legs");
    }

    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.name();;
        cat.legs();
    }
}
