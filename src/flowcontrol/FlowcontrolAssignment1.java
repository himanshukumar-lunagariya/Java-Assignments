/* Write a program to print numbers from 1 to 100 using all loops (for, while, do-while). */

package flowcontrol;

public class FlowcontrolAssignment1 {
    public static void main(String[] args) {
        System.out.println("print numbers using for loop");
        for (int i = 1; i <= 100 ; i++) {
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
        System.out.println("print numbers using while loop");
        int i=1;
        while (i <= 100) {
            System.out.print(i + " ");
            i++;
        }

        int j = 1;
        System.out.println();
        System.out.println();
        System.out.println("print numbers using do while loop");
        do {
            System.out.print(j + " ");
            j++;
        } while (j <=100);
    }
}
