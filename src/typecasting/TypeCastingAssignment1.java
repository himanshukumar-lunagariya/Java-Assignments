/* Write a Java program to demonstrate implicit type casting by
converting an int value to double and printing both values. */

package typecasting;

public class TypeCastingAssignment1 {
    private int anInt = 50;
    private double aDouble = anInt; //Implicit Type Casting

    public static void main(String[] args) {
        TypeCastingAssignment1 data = new TypeCastingAssignment1();

        System.out.println("Performing Implicit Type Casting from int to double");
        System.out.println("Integer value is: " + data.anInt);
        System.out.println("Double value of above Integer is: " + data.aDouble);
    }
}