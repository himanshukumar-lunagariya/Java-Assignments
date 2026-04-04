/* Write a Java program to find the maximum and minimum element in an array. */

package arrays;

public class ArraysAssignment1 {
    public static void main(String[] args) {
        int[] array = {10,5,20,8,25,3};
        int maximum = array[0];
        int minimum = array[0];

        for(int element : array) {
            if (element > maximum) {
                maximum = element;
            }
            if (element < minimum) {
                minimum = element;
            }
        }

        System.out.println("Maximum element in array is: " + maximum);
        System.out.println("Minimum element in array is: " + minimum);
    }
}
