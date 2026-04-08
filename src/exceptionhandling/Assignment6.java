/* Write a program to demonstrate the difference between throw and throws.
*   method fileName is throwing exception so caller should handle this
*   throw creates exception manually */

package exceptionhandling;
import java.io.IOException;

public class Assignment6 {
    public static void fileName(String name) throws IOException {
        if (name == null) {
            throw new NullPointerException("File name can not be null");
        }
        if (name.equals("Java")) {
            throw new IOException("Java file name is already taken");
        }
        System.out.println(name+ " is a valid file name");
    }

    public static void main(String[] args) {
        try {
            fileName("Himanshu");
        }
        catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }
    }
}
