/* Reverse a number using a loop. */

package flowcontrol;

public class FlowcontrolAssignment5 {
    public static void main(String[] args) {
        int number = 123456;

        while (number > 0) {
            int reverse = number % 10;
            number = number / 10;
            System.out.print(reverse);
        }
    }
}