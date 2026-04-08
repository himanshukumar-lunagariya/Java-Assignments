/* Write a program to show polymorphism using method overriding. */

package oops;

public class PolymorphismChild extends PolymorphismParent {

    @Override
    public void m1() {
        System.out.println("Child Method");
    }

    public static void main(String[] args) {
        PolymorphismParent parent = new PolymorphismParent();
        parent.m1();

        PolymorphismParent parent1 = new PolymorphismChild();
        parent1.m1();

        PolymorphismChild child = new PolymorphismChild();
        child.m1();
    }
}
