
package filehandling;

import java.io.FileInputStream;
import java.io.IOException;

public class FileInputStreamDemo {

    public static void main(String[] args) {

        String fileName = "data/byte_demo.txt";

        try (FileInputStream input = new FileInputStream(fileName)) {

            int data;

            System.out.println("File Content:");

            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("Unable to read file: " + e.getMessage());
        }
    }
}
