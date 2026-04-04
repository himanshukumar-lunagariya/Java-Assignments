/* Write a program using switch case to perform a simple calculator. */

package flowcontrol;

import java.util.Scanner;

public class FlowcontrolAssignment8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double number1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double number2 = scanner.nextDouble();

        System.out.print("Enter which operation you want to perform (+ , - , * , / ): ");
        char operation = scanner.next().charAt(0);

        switch (operation) {
            case '+':
                System.out.println("Result: " + (number1 + number2));
                break;

            case '-':
                System.out.println("Result: " + (number1 - number2));
                break;

            case '*':
                System.out.println("Result: " + (number1 * number2));
                break;

            case '/':
                if (number2 != 0)
                    System.out.println("Result: " + (number1 / number2));
                else
                    System.out.println("Cannot divide by zero");
                break;

            default:
                System.out.println("Invalid operation");
        }
    }
}
