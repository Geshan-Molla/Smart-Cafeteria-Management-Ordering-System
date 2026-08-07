public class StudentNotifier implements OrderObserver {

    @Override
    public void update(String studentName, OrderStatus status) {
        System.out.println("[Student Notification] " + studentName
                + ", your order status: " + status);
    }

}