import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FoodItemCreator vegCreator = new VegFoodCreator();
        FoodItemCreator nonVegCreator = new NonVegFoodCreator();
        FoodItemCreator beverageCreator = new BeverageCreator();
        FoodItemCreator dessertCreator = new DessertCreator();

        List<MenuItem> menu = new ArrayList<>();

        menu.add(new MenuItem(1, nonVegCreator.createFood("Chicken Biryani", 120)));
        menu.add(new MenuItem(2, nonVegCreator.createFood("Beef Tehari", 130)));
        menu.add(new MenuItem(3, vegCreator.createFood("Veg Roll", 60)));
        menu.add(new MenuItem(4, vegCreator.createFood("Khichuri", 70)));
        menu.add(new MenuItem(5, beverageCreator.createFood("Cola", 30)));
        menu.add(new MenuItem(6, beverageCreator.createFood("Lassi", 40)));
        menu.add(new MenuItem(7, dessertCreator.createFood("Ice Cream", 50)));

        System.out.println("................................");
        System.out.println(" SMART CAMPUS CAFETERIA ");
        System.out.println("................................");

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        Order order = new Order(name);

        order.attachObserver(new StudentNotifier());
        order.attachObserver(new KitchenDisplayBoard());

        while (true) {

            System.out.println("\n----------- MENU -----------");

            for (MenuItem item : menu) {
                FoodItem food = item.getFoodItem();
                System.out.println(item.getId()
                        + ". "
                        + food.getName()
                        + " ("
                        + food.getCategory()
                        + ") - Tk "
                        + food.getPrice());
            }

            System.out.println("0. Finish Order");

            System.out.print("Choose Item : ");
            
            // Safe Integer Reading
            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input! Please enter a number.");
                sc.next(); // Clear invalid input
                continue;
            }
            int choice = sc.nextInt();

            if (choice == 0)
                break;

            boolean found = false;

            for (MenuItem item : menu) {
                if (item.getId() == choice) {
                    order.addItem(item.getFoodItem());
                    System.out.println(item.getFoodItem().getName() + " Added.");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Invalid Item.");
            }
        }

        if (order.getItems().isEmpty()) {
            System.out.println("No Item Selected.");
            sc.close();
            return;
        }

        System.out.println("\n========== BILL ==========");

        for (FoodItem item : order.getItems()) {
            System.out.println(item.getName() + " - Tk " + item.getPrice());
        }

        System.out.println("--------------------------");
        System.out.println("Total : Tk " + order.getTotal());

        System.out.println("\nPayment Method");
        System.out.println("1. Cash");
        System.out.println("2. Card");

        System.out.print("Choice : ");

        int pay = 1;
        if (sc.hasNextInt()) {
            pay = sc.nextInt();
        }

        if (pay == 1) {
            order.setPaymentStrategy(new CashPayment());
        } else {
            order.setPaymentStrategy(new CardPayment());
        }

        CafeteriaManager manager = CafeteriaManager.getInstance();

        manager.placeOrder(order);

        order.checkout();

        order.setStatus(OrderStatus.PLACED);
        order.setStatus(OrderStatus.PREPARING);
        order.setStatus(OrderStatus.READY);
        order.setStatus(OrderStatus.PICKED_UP);

        System.out.println("\nActive Orders : " + manager.getOrders().size());

        System.out.println("\nThank You.");

        sc.close();
    }
}