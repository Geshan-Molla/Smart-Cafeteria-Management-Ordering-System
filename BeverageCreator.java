public class BeverageCreator extends FoodItemCreator {

    @Override
    public FoodItem createFood(String name, double price) {
        return new ConcreteFoodItem(name, price, "Beverage");
    }

}