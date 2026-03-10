/* Write a Java program that prints the minimum and maximum values of int data type
using predefined constants. */

package datatypes;

public class DataTypesAssignment8 {
    private int minValue = Integer.MIN_VALUE;
    private int maxValue = Integer.MAX_VALUE;

    public static void main(String[] args) {
        DataTypesAssignment8 data = new DataTypesAssignment8();

        System.out.println("Minimum value an Integer type data can take is: " + data.minValue);
        System.out.println("Maximum value an Integer type data can take is: " + data.maxValue);
    }
}
