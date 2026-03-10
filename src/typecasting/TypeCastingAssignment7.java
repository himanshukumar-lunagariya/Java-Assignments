/* Write a Java program that demonstrates both implicit and explicit type casting
in the same program. */

package typecasting;

public class TypeCastingAssignment7 {
    private float aFloat = 132; //Implicit type casting
    private byte aByte = (byte) aFloat; //Explicit type casting

    public static void main(String[] args) {
        TypeCastingAssignment7 data = new TypeCastingAssignment7();

        System.out.println("Implicit type casting from integer to float: " + data.aFloat);
        System.out.println("Explicit type casting from float to byte: " + data.aByte);
    }
}