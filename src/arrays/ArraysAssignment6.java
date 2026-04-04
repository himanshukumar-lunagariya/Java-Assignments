/* Write a program to remove duplicate elements from an array. */

package arrays;

public class ArraysAssignment6 {
    public static void main(String[] args) {
        int[] array = {1,2,2,3,4,4,5,1,3,6,7,4,1,8};

        for (int i = 0; i < array.length; i++) {
            int j;
            for (j = 0; j < i; j++) {
                if (array[i] == array[j])
                    break;
            }
            if(i == j)
                System.out.print(array[i] + " ");
        }
    }
}
