/* Write a Java program to demonstrate the use of char data type by
printing characters and their ASCII values.
 */


package datatypes;

public class DatatypesAssignment5 {
    private char ch = 'a';
    private int asciiValue = ch;

    public static void main(String[] args) {
        DatatypesAssignment5 data = new DatatypesAssignment5();
        System.out.println("ASCII value of " + data.ch + " is " + data.asciiValue);
    }

}
