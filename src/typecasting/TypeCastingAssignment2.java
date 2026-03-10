/* Write a Java program to demonstrate implicit type casting by
assigning a char value to an int variable and printing the result. */

package typecasting;

public class TypeCastingAssignment2 {
    private char aChar = 'H';
    private int anInt = aChar; //Implicit Type Casting

    public static void main(String[] args) {
        TypeCastingAssignment2 data = new TypeCastingAssignment2();

        System.out.println("Performing Implicit Type Casting from char to int");
        System.out.println("Char value is: " + data.aChar);
        System.out.println("Integer value of above character is: " + data.anInt);
    }
}
