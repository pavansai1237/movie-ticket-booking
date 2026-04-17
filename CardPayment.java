package payment;

import contracts.PaymentContract;

public class CardPayment extends PaymentContract {
    public CardPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Card Payment Successful ₹" + amount);
    }
}
