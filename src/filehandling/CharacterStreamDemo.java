
package filehandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CharacterStreamDemo {

    public static void main(String[] args) {

        String fileName = "data/character_demo.txt";

        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write("SpacePark Parking Management System");
            writer.close();

            System.out.println("Text written successfully.");

            FileReader reader = new FileReader(fileName);

            int character;

            System.out.println("Reading text:");

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
