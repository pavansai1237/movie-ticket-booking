package user;

import contracts.UserContract;
import utils.OTPGenerator;
import java.util.Scanner;

public class UserService extends UserContract {

    private String name;
    private String phone;
    private Scanner sc = new Scanner(System.in);

    @Override
    public void register() {
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Mobile Number: ");
        phone = sc.nextLine();

        int otp = OTPGenerator.generateOTP();
        System.out.println("OTP sent to mobile: " + otp);

        System.out.print("Enter OTP: ");
        if (otp != sc.nextInt()) {
            System.out.println("Invalid OTP. Exit.");
            System.exit(0);
        }
        sc.nextLine();
    }

    @Override
    public void login() {
        System.out.print("Enter Mobile Number: ");
        sc.nextLine();
        int otp = OTPGenerator.generateOTP();
        System.out.println("OTP sent: " + otp);
        System.out.print("Enter OTP: ");
        sc.nextInt();
        sc.nextLine();
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
}
