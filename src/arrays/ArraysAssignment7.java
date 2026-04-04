/* Find the sum and average of array elements. */

package arrays;

public class ArraysAssignment7 {
    public static void main(String[] args) {
        int[] array = {10,20,10,5,70,20,15};
        int sum = 0;
        float average = 0;

        for (int i = 0; i < array.length; i++) {
                sum = sum + array[i];
                average = (float) sum / array.length;
        }
        System.out.println("Sum of array elements: " +sum);
        System.out.println("Average of array elements: " +average);
    }
}
