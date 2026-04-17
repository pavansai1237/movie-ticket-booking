package movie;

import contracts.MovieContract;
import java.util.Scanner;

public class MovieService extends MovieContract {

    private Scanner sc = new Scanner(System.in);
    private String movieName;

    @Override
    public void searchMovie() {
        System.out.println("Search Movie By:");
        System.out.println("1. Movie Name");
        System.out.println("2. Location");
        sc.nextInt();
        sc.nextLine();

        System.out.println("Available Movies:");
        System.out.println("1. Leo - Hyderabad");
        System.out.println("2. Salaar - Warangal");
        System.out.println("3. Pushpa - Karimnagar");

        System.out.print("Select Movie: ");
        int ch = sc.nextInt();
        movieName = (ch == 1) ? "Leo" : (ch == 2) ? "Salaar" : "Pushpa";
    }

    @Override
    public double selectSeats() {
        System.out.println("Seat Types:");
        System.out.println("1. Balcony ₹250");
        System.out.println("2. Platinum ₹350");

        int type = sc.nextInt();
        System.out.print("Number of seats: ");
        int count = sc.nextInt();

        return (type == 1 ? 250 : 350) * count;
    }

    public String getMovieName() {
        return movieName;
    }
}
