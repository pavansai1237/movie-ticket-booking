package payment;

import contracts.PaymentContract;

public class WalletPayment extends PaymentContract {
    public WalletPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Wallet Payment Successful ₹" + amount);
    }
}
