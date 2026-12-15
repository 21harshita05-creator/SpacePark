package testing;

import model.Booking;
import model.ParkingSlot;
import service.BookingService;
import service.QueueManager;
import service.SlotAllocationService;

public class BookingTest {

    public static void main(String[] args) {
        SlotAllocationService allocation = new SlotAllocationService();
        QueueManager queue = new QueueManager();
        BookingService bookingService = new BookingService(allocation, queue);

        try {
            allocation.addSlot(new ParkingSlot("B01", "Car"));

            Booking first = bookingService.createBooking(
                    "BK101", "PB10AB1234", "Car");
            check(first.getStatus().equals("ALLOCATED"),
                    "Booking should receive an available slot");
            check(first.getSlotId().equals("B01"),
                    "Booking should store the allocated slot ID");

            Booking second = bookingService.createBooking(
                    "BK102", "PB10CD5678", "Car");
            check(second.getStatus().equals("WAITING"),
                    "Booking should wait when no slot is available");
            check(queue.getQueueSize() == 1,
                    "Waiting booking should enter the queue");

            boolean duplicateCaught = false;
            try {
                bookingService.createBooking("BK101", "PB10EF9999", "Car");
            } catch (IllegalArgumentException e) {
                duplicateCaught = true;
                System.out.println("Expected duplicate-booking error: " + e.getMessage());
            }
            check(duplicateCaught, "Duplicate booking ID should be rejected");

            check(bookingService.getBooking("BK101") == first,
                    "Booking should be retrievable by ID");

            allocation.releaseSlot("B01");
            bookingService.processWaitingQueue();
            check(second.getStatus().equals("ALLOCATED"),
                    "Waiting booking should be allocated after a slot is released");
            check(queue.getQueueSize() == 0,
                    "Allocated booking should be removed from waiting queue");

            System.out.println("BookingTest: ALL TESTS PASSED");
        } catch (Exception e) {
            System.out.println("BookingTest FAILED: " + e.getMessage());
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
