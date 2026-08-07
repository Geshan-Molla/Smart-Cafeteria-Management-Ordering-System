import java.util.ArrayList;
import java.util.List;

public class CafeteriaManager {

    private static CafeteriaManager instance;
    private List<Order> orders;

    private CafeteriaManager() {
        orders = new ArrayList<>();
    }

    public static CafeteriaManager getInstance() {

        if (instance == null) {
            instance = new CafeteriaManager();
        }

        return instance;
    }

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }

}