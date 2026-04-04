/* Check whether a number is prime or not. */

package flowcontrol;

import java.util.Scanner;

public class FlowcontrolAssignment3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = Integer.parseInt(scanner.nextLine());
        int flag = 0;

        for(int i = 2; i <= number/2; i++)
            if(number % i == 0)
                flag = 1;
        System.out.println(flag == 0 ? number + " is a prime number" : number + " is not a prime number");
    }
}
