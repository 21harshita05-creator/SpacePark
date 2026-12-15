package threading;
import model.Booking;
import service.BookingService;
import service.ParkingService;
import service.QueueManager;
import service.SlotAllocationService;
import model.ParkingSlot;
public class ConcurrentBookingService {
    public static void main(String[] args) throws InterruptedException {
        SlotAllocationService allocation = new SlotAllocationService();
        allocation.addSlot(new ParkingSlot("A1", "Car"));
        allocation.addSlot(new ParkingSlot("A2", "Car"));
        QueueManager queue = new QueueManager();
        BookingService bookingService = new BookingService(allocation, queue);
        Runnable customer1 = () -> create(bookingService, "B201", "PB01AA1111");
        Runnable customer2 = () -> create(bookingService, "B202", "PB02BB2222");
        Runnable customer3 = () -> create(bookingService, "B203", "PB03CC3333");
        Thread t1 = new Thread(customer1, "Customer-1");
        Thread t2 = new Thread(customer2, "Customer-2");
        Thread t3 = new Thread(customer3, "Customer-3");
        t1.start(); t2.start(); t3.start();
        t1.join(); t2.join(); t3.join();
        System.out.println("\nFinal booking records:");
        bookingService.displayBookings();
        System.out.println("Waiting queue size: " + queue.getQueueSize());
    }
    private static void create(BookingService service, String id, String vehicle) {
        try {
            Booking booking = service.createBooking(id, vehicle, "Car");
            System.out.println(Thread.currentThread().getName() + " -> " + booking.getStatus());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}