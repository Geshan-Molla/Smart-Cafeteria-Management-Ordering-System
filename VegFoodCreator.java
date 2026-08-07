public class VegFoodCreator extends FoodItemCreator {

    @Override
    public FoodItem createFood(String name, double price) {
        return new ConcreteFoodItem(name, price, "Veg");
    }

}