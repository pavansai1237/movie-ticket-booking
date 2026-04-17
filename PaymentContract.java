package contracts;

public abstract class PaymentContract {
    protected double amount;

    public PaymentContract(double amount) {
        this.amount = amount;
    }

    public abstract void pay();
}
