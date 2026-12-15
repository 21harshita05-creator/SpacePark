
package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ParkingDataImporter {

    public void importParkingData(String fileName) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length < 4) {
                    System.out.println("Invalid record: " + line);
                    continue;
                }

                System.out.println("Ticket ID: " + data[0]);
                System.out.println("Vehicle: " + data[1]);
                System.out.println("Slot: " + data[2]);
                System.out.println("Fee: " + data[3]);
                System.out.println("--------------------");
            }

            System.out.println("Import completed.");

        } catch (IOException e) {
            System.out.println("Import error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        ParkingDataImporter importer = new ParkingDataImporter();

        importer.importParkingData("data/parking.csv");
    }
}
