/* Print different patterns (triangle, pyramid, inverted triangle). */

package flowcontrol;

public class FlowcontrolAssignment7 {
    public static void main(String[] args) {

        // Print Triangle
        System.out.println();
        System.out.println("Triangle");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println("*");
        }

        // Print Pyramid
        System.out.println();
        System.out.println();
        System.out.println("Pyramid");
        for (int i = 1; i <= 5; i++) {
            // print spaces
            for (int j = i; j < 5; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Print Inverted Triangle
        System.out.println();
        System.out.println();
        System.out.println("Inverted Triangle");
        for (int i = 0; i < 5; i++) {
            for (int j = 4; j > i; j--) {
                System.out.print("*");
            }
            System.out.println("*");
        }
    }
}
