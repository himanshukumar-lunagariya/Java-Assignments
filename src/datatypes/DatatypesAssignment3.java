//Write a Java program that calculates the sum of two integers and prints the result.

package datatypes;

public class DatatypesAssignment3 {
    private int number1 = 10;
    private int number2 = 20;
    private int result = number1 + number2;

    public static void main(String[] args) {
        DatatypesAssignment3 data = new DatatypesAssignment3();
        System.out.println("Sum of " + data.number1 + " and " + data.number2 + " is " + data.result);
    }
}
