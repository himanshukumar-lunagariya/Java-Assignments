/* Sort an array in ascending order (without using built-in sort). */

package arrays;

public class ArraysAssignment5 {
    public static void main(String[] args) {
        int[] array = {10,5,20,8,25,3};
        int base;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {

                    base = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = base;
                }
            }
        }

        System.out.println("Sorting of array in ascending order");
        for (int element : array) {
            System.out.print(element + " ");
        }
    }
}
