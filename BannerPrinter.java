package utils;

public class BannerPrinter {

    public static void welcome() {
        System.out.println("========================================");
        System.out.println("   🎬🎬  WELCOME TO MOVIE BOOKING  🎬🎬   ");
        System.out.println("========================================");
    }

    public static void greet(String name) {
        System.out.println("========================================");
        System.out.println("      🎉 WELCOME " + name.toUpperCase() + " 🎉");
        System.out.println("========================================");
    }
}
