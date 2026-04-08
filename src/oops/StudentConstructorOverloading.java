/* Write a program demonstrating constructor overloading. */

package oops;

public class StudentConstructorOverloading {

    StudentConstructorOverloading() {
        System.out.println("No Argument Constructor");
    }

    StudentConstructorOverloading(String name) {
        System.out.println("String Argument Constructor");
    }

    StudentConstructorOverloading(int rollNo) {
        System.out.println("Integer Argument Constructor");
    }

    public static void main(String[] args) {
        StudentConstructorOverloading student = new StudentConstructorOverloading();
        StudentConstructorOverloading student1 = new StudentConstructorOverloading("Himanshu");
        StudentConstructorOverloading student2 = new StudentConstructorOverloading(101);
    }
}
