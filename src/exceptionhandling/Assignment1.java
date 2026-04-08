/* Write a program that takes two numbers from the user and handles ArithmeticException
    if division by zero occurs. */

package exceptionhandling;

import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int number1 = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter second number: ");
        int number2 = Integer.parseInt(scanner.nextLine());

        try {
            System.out.println("Division of above numbers are: " + number1 / number2);
        }
        catch (ArithmeticException ae) {
            ae.printStackTrace();
        }
    }
}

