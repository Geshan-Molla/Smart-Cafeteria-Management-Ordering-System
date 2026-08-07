public class ConcreteFoodItem implements FoodItem {

    private String name;
    private double price;
    private String category;

    public ConcreteFoodItem(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getCategory() {
        return category;
    }
}