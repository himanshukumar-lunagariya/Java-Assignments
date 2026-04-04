/* Print the Fibonacci series up to N terms. */

package flowcontrol;

public class FlowcontrolAssignment4 {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        int n = 10;
        System.out.print(first + " " + second + " ");

        for (int i = 3; i < n; i++) {
            int answer = first + second;
            System.out.print(answer + " ");
            first = second;
            second = answer;
        }
    }
}
