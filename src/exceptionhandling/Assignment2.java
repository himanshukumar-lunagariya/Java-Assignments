/* Create a program that reads an integer from user input and handles InputMismatchException. */

package exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number: ");

        try {
            int number = Integer.parseInt(String.valueOf(scanner.nextInt()));
        }
        catch (InputMismatchException e) {
            e.printStackTrace();
        }
    }
}
