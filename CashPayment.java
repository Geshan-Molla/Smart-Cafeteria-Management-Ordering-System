public class CashPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("\nPayment Successful!");
        System.out.println("Paid Tk " + amount + " by Cash.");
        return true;
    }

}