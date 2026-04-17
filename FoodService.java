package food;

import contracts.FoodContract;
import java.util.Scanner;

public class FoodService extends FoodContract {

    private Scanner sc = new Scanner(System.in);

    @Override
    public double orderFood() {
        System.out.println("Would you like snacks?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        if (sc.nextInt() == 2) return 0;

        System.out.println("1. Popcorn ₹120");
        System.out.println("2. Coke ₹80");
        System.out.println("3. Combo ₹180");

        int choice = sc.nextInt();
        return choice == 1 ? 120 : choice == 2 ? 80 : 180;
    }
}
