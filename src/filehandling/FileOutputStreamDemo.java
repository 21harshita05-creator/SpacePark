
package filehandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamDemo {

    public static void main(String[] args) {

        String fileName = "data/output_demo.txt";

        String message = "SpacePark: Smart Parking System";

        try (FileOutputStream output = new FileOutputStream(fileName)) {

            output.write(message.getBytes());

            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Unable to write file: " + e.getMessage());
        }
    }
}
