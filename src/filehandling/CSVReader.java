
package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static void readCSV(String fileName) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] values = line.split(",");

                for (String value : values) {
                    System.out.print(value.trim() + " | ");
                }

                System.out.println();
            }

        } catch (IOException e) {
            System.out.println("CSV reading error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        readCSV("data/parking.csv");
    }
}
