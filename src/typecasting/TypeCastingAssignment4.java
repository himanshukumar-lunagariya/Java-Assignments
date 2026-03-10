/* Write a Java program to convert a long value into an int
using explicit type casting and print both values. */

package typecasting;

public class TypeCastingAssignment4 {
    private long aLong = 5147483648L;
    private int anInt = (int) aLong; //Explicit Type Casting

    public static void main(String[] args) {
        TypeCastingAssignment4 data = new TypeCastingAssignment4();

        System.out.println("Performing Explicit Type Casting from long to int");
        System.out.println("Long value is: " + data.aLong);
        System.out.println("Integer value of above long is: " + data.anInt);
    }
}
