/* Write a program to merge two arrays into a single array. */

package arrays;

public class ArraysAssignment8 {
    public static void main(String[] args) {
        int[] array1 = {10,20};
        int[] array2 = {30,40,50};
        int[] merged = new int[array1.length + array2.length];

        for (int i = 0; i < array1.length; i++) {
            merged[i] = array1[i];
        }

        for (int i = 0; i < array2.length; i++) {
            merged[array1.length + i] = array2[i];
        }

        System.out.println("Merged Array");
        for (int element : merged) {
            System.out.print(element + " ");
        }
    }
}
