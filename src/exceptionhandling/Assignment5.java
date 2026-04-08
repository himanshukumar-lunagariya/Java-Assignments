/* Create a method that reads data from a file and handles IOException properly using throws keyword. */

package exceptionhandling;

import java.io.*;

public class Assignment5 {

    public void readingData() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("/Users/himanshukumarlunagariya/Downloads/latest.rtf"));
        String line;
        while ((line = bufferedReader.readLine()) != null ) {
            System.out.println(line);
        }
    }

    public static void main(String[] args) throws IOException {
        Assignment5 object = new Assignment5();
        object.readingData();
    }
}
