/* Write a Java program that declares variables of the following data types:
int, float, double, char, boolean, long, and prints their values.
 */

package datatypes;

public class DataTypesAssignment1 {
    private int anInt = 10;
    private float aFloat = 10.1f;
    private double aDouble = 10.50589;
    private char aChar = 'a';
    private boolean aBoolean = true;
    private long aLong = 16893;

    public static void main(String[] args) {
        DataTypesAssignment1 data = new DataTypesAssignment1();

        System.out.println("int value: " + data.anInt);
        System.out.println("float value: " + data.aFloat);
        System.out.println("double value: " + data.aDouble);
        System.out.println("character value: " + data.aChar);
        System.out.println("boolean value: " + data.aBoolean);
        System.out.println("long value: " + data.aLong);
    }
}
