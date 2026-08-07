public class KitchenDisplayBoard implements OrderObserver {

    @Override
    public void update(String studentName, OrderStatus status) {
        System.out.println("[Kitchen Display] "
                + studentName + "'s Order : " + status);
    }

}