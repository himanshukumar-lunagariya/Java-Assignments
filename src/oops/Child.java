/* Write a program to show method overriding. */

package oops;

public class Child extends Parent{

    @Override
    public void marry() {
        System.out.println("Can marry to boy as well");
    }

    public static void main(String[] args) {
        Child child = new Child();
        child.property();
        child.marry();
    }
}
