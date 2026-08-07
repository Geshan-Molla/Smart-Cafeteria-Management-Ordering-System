public class MenuItem {

    private int id;
    private FoodItem foodItem;

    public MenuItem(int id, FoodItem foodItem) {
        this.id = id;
        this.foodItem = foodItem;
    }

    public int getId() {
        return id;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }
}