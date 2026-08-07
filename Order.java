import java.util.ArrayList;
import java.util.List;

public class Order {

    private String studentName;
    private List<FoodItem> items;
    private List<OrderObserver> observers;
    private PaymentStrategy paymentStrategy;
    private OrderStatus status;

    public Order(String studentName) {
        this.studentName = studentName;
        this.items = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.status = OrderStatus.PLACED;
    }

    public void addItem(FoodItem item) {
        items.add(item);
    }

    public List<FoodItem> getItems() {
        return items;
    }

    public void attachObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public double getTotal() {
        double total = 0;

        for (FoodItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    public void checkout() {

        if (paymentStrategy == null) {
            System.out.println("Please select a payment method.");
            return;
        }

        paymentStrategy.pay(getTotal());
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        notifyObservers();
    }

    private void notifyObservers() {

        for (OrderObserver observer : observers) {
            observer.update(studentName, status);
        }

    }

}