/* Write a program to reverse an array without using another array. */
package arrays;

public class ArraysAssignment2 {
    public static void main(String[] args) {
        int[] array = {10,20,30,40,50,60,70,80};

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
    }
}
