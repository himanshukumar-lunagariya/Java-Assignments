/*Write a Java program to store and print student details such as
roll number, name initial (char), marks, and result status (boolean) using appropriate data types.
 */

package datatypes;

public class DataTypesAssignment2 {
    private int rollNo = 100;
    private char nameInitial = 'H';
    private double marks = 92.50;
    private boolean resultStatus = true;

    public static void main(String[] args) {
        DataTypesAssignment2 data = new DataTypesAssignment2();

        System.out.println("Student rollno is: " + data.rollNo);
        System.out.println("Student name initial is: " + data.nameInitial);
        System.out.println("Student marks is :" + data.marks);
        System.out.println("Student result status is: " + data.resultStatus);
    }
}
