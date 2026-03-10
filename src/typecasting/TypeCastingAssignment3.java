/* Write a Java program to demonstrate explicit type casting by
converting a double value to int. */

package typecasting;

public class TypeCastingAssignment3 {
    private double aDouble = 873.346 ;
    private int anInt = (int) aDouble; //Explicit Type Casting

    public static void main(String[] args) {
        TypeCastingAssignment3 data = new TypeCastingAssignment3();

        System.out.println("Performing Explicit Type Casting from double to int");
        System.out.println("Double value is: " + data.aDouble);
        System.out.println("Integer value of above double is: " + data.anInt);
    }
}
