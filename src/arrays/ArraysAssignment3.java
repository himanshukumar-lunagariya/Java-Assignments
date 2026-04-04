/* Find the second largest element in an array. */
package arrays;

public class ArraysAssignment3 {
    public static void main(String[] args) {
        int[] array = {10,20,4,34,80,26,99};
        int largestElement = array[0];
        int secondLargestElement = array[0];

        for (int element : array) {
            if (element > largestElement) {
                secondLargestElement = largestElement;
                largestElement = element;
            }
            else if (element > secondLargestElement && element != largestElement) {
                secondLargestElement = element;
            }
        }

        System.out.println("Second Largest Element in array is: " + secondLargestElement);
    }
}
