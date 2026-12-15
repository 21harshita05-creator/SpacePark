
package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class CSVWriter {

    public static void writeCSV(String fileName) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("TicketID,Vehicle,Slot,ParkingFee\n");
            writer.write("T001,Car,P01,100\n");
            writer.write("T002,Bike,P02,50\n");
            writer.write("T003,Electric Car,P03,150\n");

            System.out.println("CSV file created successfully.");

        } catch (IOException e) {
            System.out.println("CSV writing error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        writeCSV("data/parking.csv");
    }
}
