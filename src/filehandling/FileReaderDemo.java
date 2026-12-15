
package filehandling;

import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {

    public static void main(String[] args) {

        String fileName = "data/character_demo.txt";

        try (FileReader reader = new FileReader(fileName)) {

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }
    }
}
