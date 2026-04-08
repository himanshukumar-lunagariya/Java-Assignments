/* Write a program that demonstrates:
 • try
 • catch
 • finally
 • multiple catch blocks */

package exceptionhandling;

import java.util.Scanner;

public class Assignment4 {
    public static void main(String[] args) {
        int[] array = {10,20,30,40};
        int number = 10;

        try {
            for (int i = 0; i <= array.length; i++) {
                System.out.println(array[i] / number);
            }
        }
        catch (ArithmeticException e) {
            e.printStackTrace();
        }
        catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            System.out.println("Finally block executes before terminating..");
        }
    }
}
