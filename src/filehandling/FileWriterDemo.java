
package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {

    public static void main(String[] args) {

        String fileName = "data/parking_demo.txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("SpacePark Parking Details\n");
            writer.write("Vehicle: Car\n");
            writer.write("Slot: P01\n");
            writer.write("Parking Fee: Rs. 100\n");

            System.out.println("Parking details saved.");

        } catch (IOException e) {
            System.out.println("Writing error: " + e.getMessage());
        }
    }
}
