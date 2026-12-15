
package filehandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo {

    public static void main(String[] args) {

        String fileName = "data/byte_demo.txt";

        try {
            FileOutputStream output = new FileOutputStream(fileName);

            String message = "Welcome to SpacePark";

            output.write(message.getBytes());
            output.close();

            System.out.println("Data written successfully.");

            FileInputStream input = new FileInputStream(fileName);

            int data;

            System.out.println("Reading file:");

            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }

            input.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
