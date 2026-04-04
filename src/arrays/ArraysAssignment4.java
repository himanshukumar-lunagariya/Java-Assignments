/* Write a program to count even and odd numbers in an array. */
package arrays;

public class ArraysAssignment4 {
    public static void main(String[] args) {
        int[] array = {49,82,73,10,30,22,4,68};
        int even = 0;
        int odd = 0;

        for(int element : array) {
            if ((element % 2) == 0)
                even = even + 1;
            else
                odd = odd + 1;
        }

        System.out.println("Even numbers in array are: " +even);
        System.out.println("Odd numbers in array are: " +odd);
    }
}
