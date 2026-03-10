/* Write a Java program where a double value representing marks is converted to int
and displayed */

package typecasting;

public class TypeCastingAssignment8 {
    private double marks = 89.50D;

    public static void main(String[] args) {
        TypeCastingAssignment8 data = new TypeCastingAssignment8();

        System.out.println("Marks: " + (int)(data.marks));
    }
}
