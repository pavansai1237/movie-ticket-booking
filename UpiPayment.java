package payment;

import contracts.PaymentContract;
import utils.OTPGenerator;
import java.util.Scanner;

public class UpiPayment extends PaymentContract {

    private Scanner sc = new Scanner(System.in);

    public UpiPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Select UPI App:");
        System.out.println("1. PhonePe");
        System.out.println("2. Google Pay");
        System.out.println("3. Paytm");
        sc.nextInt();

        System.out.print("Enter Mobile Number: ");
        sc.next();

        int otp = OTPGenerator.generateOTP();
        System.out.println("OTP: " + otp);
        System.out.print("Enter OTP: ");
        sc.nextInt();

        System.out.print("Enter IFSC Code: ");
        sc.next();

        System.out.print("Set 6-digit UPI PIN: ");
        int pin = sc.nextInt();

        System.out.println("Redirecting to UPI App...");
        System.out.print("Enter UPI PIN: ");
        int confirm = sc.nextInt();

        if (pin == confirm)
            System.out.println("UPI Payment Successful ₹" + amount);
        else
            System.out.println("Payment Failed");
    }
}
