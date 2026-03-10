//Write a Java program that converts an int value into a byte and prints the result.

package typecasting;

public class TypeCastingAssignment6 {
    private int anInt = 129;
    private byte aByte = (byte) anInt; //Explicit Type Casting

    public static void main(String[] args) {
        TypeCastingAssignment6 data = new TypeCastingAssignment6();

        System.out.println("Performing Explicit Type Casting from int to byte");
        System.out.println("Integer value is: " + data.anInt);
        System.out.println("Byte value of above integer is: " + data.aByte);
    }
}