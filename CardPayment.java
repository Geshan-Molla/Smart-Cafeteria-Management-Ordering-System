public class CardPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("\nPayment Successful!");
        System.out.println("Paid Tk " + amount + " by Card.");
        return true;
    }

}