/* Create a custom exception InvalidAgeException.
 • Throw it if age is less than 18.
 • Handle it properly in main method. */

package exceptionhandling;
import java.util.Scanner;

public class InvalidAgeException extends RuntimeException{

    public InvalidAgeException(String message) {
        super(message);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = Integer.parseInt(String.valueOf(scanner.nextInt()));

        try {
            if (age < 18) {
                throw new InvalidAgeException("Age is invalid");
            }
            System.out.println("Age verified successfully");
        }
        catch (InvalidAgeException e) {
            e.printStackTrace();
        }
    }
}
