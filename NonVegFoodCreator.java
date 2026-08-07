public class NonVegFoodCreator extends FoodItemCreator {

    @Override
    public FoodItem createFood(String name, double price) {
        return new ConcreteFoodItem(name, price, "Non-Veg");
    }

}