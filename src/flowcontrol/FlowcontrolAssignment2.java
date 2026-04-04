/* Print the multiplication table of a given number. */
package flowcontrol;

import java.util.Scanner;

public class FlowcontrolAssignment2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of table: ");
        int number = Integer.parseInt(scanner.nextLine());
        System.out.println("table of " + number + " is:");

        for (int i = 1; i <=10 ; i++) {
            int answer = i * number;
            System.out.println(number + " * " + i + " = " + answer);
        }
    }
}
