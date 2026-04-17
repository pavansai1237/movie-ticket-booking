package booking;

import java.util.Random;

public class BookingService {
    public static void showTicket(String name, String movie) {
        Random r = new Random();
        System.out.println("========================================");
        System.out.println(" 🎟 BOOKING SUCCESSFUL 🎟");
        System.out.println("Name  : " + name);
        System.out.println("Movie : " + movie);
        System.out.println("Seats : B" + (r.nextInt(50) + 1));
        System.out.println("========================================");
    }
}
