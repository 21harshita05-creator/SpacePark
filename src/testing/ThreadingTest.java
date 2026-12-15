package testing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.ParkingSlot;
import service.SlotAllocationService;

public class ThreadingTest {

    public static void main(String[] args) throws InterruptedException {
        SlotAllocationService allocation = new SlotAllocationService();
        for (int i = 1; i <= 5; i++) {
            allocation.addSlot(new ParkingSlot("C0" + i, "Car"));
        }

        List<ParkingSlot> successfulAllocations =
                Collections.synchronizedList(new ArrayList<>());
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            Thread thread = new Thread(() -> {
                ParkingSlot slot = allocation.allocateSlot("Car");
                if (slot != null) {
                    successfulAllocations.add(slot);
                }
            });
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        check(successfulAllocations.size() == 5,
                "Exactly five threads should allocate the five available slots");

        List<String> allocatedIds = new ArrayList<>();
        for (ParkingSlot slot : successfulAllocations) {
            check(!allocatedIds.contains(slot.getSlotId()),
                    "A parking slot must not be allocated twice");
            allocatedIds.add(slot.getSlotId());
        }

        check(allocation.getAvailableSlots("Car").isEmpty(),
                "No car slots should remain available");

        System.out.println("ThreadingTest: ALL TESTS PASSED");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("PASS: " + message);
    }
}
