//Write a Java program that converts a float value to int using explicit type casting.

package typecasting;

public class TypeCastingAssignment5 {
    private float aFloat = 168.36F;
    private int anInt = (int) aFloat; //Explicit Type Casting

    public static void main(String[] args) {
        TypeCastingAssignment5 data = new TypeCastingAssignment5();

        System.out.println("Performing Explicit Type Casting from float to int");
        System.out.println("Float value is: " + data.aFloat);
        System.out.println("Integer value of above float is: " + data.anInt);
    }
}
