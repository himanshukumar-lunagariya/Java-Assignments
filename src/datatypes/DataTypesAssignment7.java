/* Write a Java program that declares all primitive data types and
prints their values in a formatted output. */

package datatypes;

public class DataTypesAssignment7 {
    private byte aByte = 101;
    private short aShort = 3784;
    private int anInt = 10;
    private float aFloat = 10.1f;
    private double aDouble = 10.50589D;
    private char aChar = 'a';
    private boolean aBoolean = true;
    private long aLong = 16893L;

    public static void main(String[] args) {
        DataTypesAssignment7 data = new DataTypesAssignment7();

        System.out.println("byte value: " + data.aByte);
        System.out.println("short value: " + data.aShort);
        System.out.println("int value: " + data.anInt);
        System.out.println("float value: " + data.aFloat);
        System.out.println("double value: " + data.aDouble);
        System.out.println("character value: " + data.aChar);
        System.out.println("boolean value: " + data.aBoolean);
        System.out.println("long value: " + data.aLong);
    }
}