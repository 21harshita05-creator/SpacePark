
package testing;

import filehandling.CSVWriter;
import filehandling.CSVReader;

import java.io.File;

public class FileHandlingTest {

    public static void main(String[] args) {

        System.out.println("=== FILE HANDLING TEST ===");

        String fileName = "data/testing_parking.csv";

        try {
            File directory = new File("data");

            if (!directory.exists()) {
                directory.mkdirs();
            }

            CSVWriter.writeCSV(fileName);

            File file = new File(fileName);

            if (file.exists() && file.length() > 0) {
                System.out.println("PASS: CSV file creation test");
            } else {
                System.out.println("FAIL: CSV file creation test");
                return;
            }

            System.out.println("\nReading CSV file:");

            CSVReader.readCSV(fileName);

            System.out.println("\nPASS: CSV reading test");

        } catch (Exception e) {
            System.out.println("File handling test error: "
                    + e.getMessage());
        }
    }
}
