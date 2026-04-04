/* Find the factorial of a number using a loop. */

package flowcontrol;

import java.util.Scanner;

public class FlowcontrolAssignment10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Number between 1 to 10: ");
        int number = Integer.parseInt(scanner.nextLine());
        int result = 1;

        for (int i = 1; i <= number; i++) {
           result = result * i;
        }
        System.out.println("Factorial of number " + number + " is " +result);
    }
}
