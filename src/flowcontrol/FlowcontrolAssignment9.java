/* Count the number of digits in a number. */

package flowcontrol;

import java.util.Scanner;

public class FlowcontrolAssignment9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = Integer.parseInt(scanner.nextLine());
        int count = 0;

        while(number != 0) {
            number = number / 10;
            count++;
        }
        System.out.println("entered number has " + count + " digits");
    }
}
