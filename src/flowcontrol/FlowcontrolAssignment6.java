/* Check whether a number is a palindrome. */

package flowcontrol;

import java.util.Scanner;

public class FlowcontrolAssignment6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = Integer.parseInt(scanner.nextLine());
        int original = number;
        int reverse = 0;

        while (number > 0) {
            int digit = number % 10;
            number = number / 10;
            reverse = reverse * 10 + digit;
        }

        System.out.println(original == reverse ? original + " is a prime number." : original + " is not a prime number.");
    }
}