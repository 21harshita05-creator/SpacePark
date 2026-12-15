package testing;

import exception.InvalidSlotException;
import model.ParkingSlot;
import service.SlotAllocationService;

public class ParkingAllocationTest {

    public static void main(String[] args) {
        SlotAllocationService service = new SlotAllocationService();

        try {
            ParkingSlot carSlot = new ParkingSlot("T01", "Car");
            service.addSlot(carSlot);

            check(service.getAvailableSlots("Car").size() == 1,
                    "New slot should be available");

            ParkingSlot allocated = service.allocateSlot("Car");
            check(allocated != null, "Car slot should be allocated");
            check(!allocated.isAvailable(), "Allocated slot should be occupied");

            check(service.allocateSlot("Car") == null,
                    "No second car slot should be available");

            service.releaseSlot("T01");
            check(service.findSlot("T01").isAvailable(),
                    "Released slot should become available");

            service.setMaintenance("T01", true);
            check(!service.findSlot("T01").isAvailable(),
                    "Maintenance slot should not be available");

            service.setMaintenance("T01", false);
            check(service.findSlot("T01").isAvailable(),
                    "Slot should become available after maintenance");

            boolean invalidSlotCaught = false;
            try {
                service.findSlot("UNKNOWN");
            } catch (InvalidSlotException e) {
                invalidSlotCaught = true;
                System.out.println("Expected invalid-slot error: " + e.getMessage());
            }
            check(invalidSlotCaught, "Unknown slot should throw InvalidSlotException");

            System.out.println("ParkingAllocationTest: ALL TESTS PASSED");
        } catch (Exception e) {
            System.out.println("ParkingAllocationTest FAILED: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("PASS: " + message);
    }
}
