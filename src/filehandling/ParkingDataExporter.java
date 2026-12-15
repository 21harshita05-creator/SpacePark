
package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class ParkingDataExporter {

    public void exportParkingData(String fileName) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("TicketID,Vehicle,Slot,ParkingFee\n");

            writer.write("T001,Car,P01,100\n");
            writer.write("T002,Bike,P02,50\n");
            writer.write("T003,Electric Car,P03,150\n");

            System.out.println("Parking data exported successfully.");

        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        ParkingDataExporter exporter = new ParkingDataExporter();

        exporter.exportParkingData("data/exported_parking.csv");
    }
}
