package app;

import contracts.*;
import user.*;
import movie.*;
import food.*;
import payment.*;
import booking.*;
import utils.*;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BannerPrinter.welcome();

        System.out.println("1. New User");
        System.out.println("2. Existing User");
        int choice = sc.nextInt();
        sc.nextLine();

        UserContract user = new UserService();
        if (choice == 1) user.register();
        else user.login();

        BannerPrinter.greet(user.getName());

        MovieContract movie = new MovieService();
        movie.searchMovie();
        double ticketAmount = movie.selectSeats();

        FoodContract food = new FoodService();
        double foodAmount = food.orderFood();

        double total = ticketAmount + foodAmount;
        System.out.println("Total Bill: ₹" + total);

        System.out.println("Payment Mode:");
        System.out.println("1. Card");
        System.out.println("2. UPI");
        System.out.println("3. Wallet");

        int pay = sc.nextInt();
        PaymentContract payment =
                pay == 1 ? new CardPayment(total) :
                pay == 2 ? new UpiPayment(total) :
                           new WalletPayment(total);

        payment.pay();
        BookingService.showTicket(user.getName(), movie.getMovieName());
    }
}
